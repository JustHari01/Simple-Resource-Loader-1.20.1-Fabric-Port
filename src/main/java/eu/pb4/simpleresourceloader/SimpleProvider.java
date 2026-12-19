package eu.pb4.simpleresourceloader;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resource.*;
import net.minecraft.text.Text;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Consumer;

public record SimpleProvider(ResourceType type) implements ResourcePackProvider {
    @Override
    public void register(Consumer<ResourcePackProfile> profileAdder) {
        for (boolean sided : List.of(true, false)) {
            String prefix = "srl_" + (sided ? switch (type) {
                case SERVER_DATA -> "dp";
                case CLIENT_RESOURCES -> "rp";
            } : "cm");
            for (boolean required : List.of(true, false)) {
                Path base = getPath(sided ? type : null, required);
                if (!Files.isDirectory(base)) continue;
                try {
                    // Minecraft 1.20.1's boolean controls pack opening. Do not enable symlinks.
                    FileResourcePackProvider.forEachProfile(base, false, (path, factory) -> {
                        String name = path.getFileName().toString();
                        ResourcePackProfile profile = ResourcePackProfile.create(prefix + "/" + name,
                            Text.literal(name), required, factory, type,
                            ResourcePackProfile.InsertionPosition.TOP, ResourcePackSource.BUILTIN);
                        if (profile != null) profileAdder.accept(profile);
                    });
                } catch (IOException e) {
                    System.err.println("Could not read resource packs in " + base + ": " + e);
                }
            }
        }
    }

    public static Path getPath(ResourceType type, boolean required) {
        String name = type == null ? "common" : switch (type) {
            case SERVER_DATA -> "datapack";
            case CLIENT_RESOURCES -> "resourcepack";
        };
        return FabricLoader.getInstance().getGameDir().resolve("resources/" + name + "/" + (required ? "required" : "optional"));
    }
}
