package org.aind.omezarr;

import org.aind.omezarr.zarr.ExternalZarrStore;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class OmeZarrGroupFactory {

    public static final String ZarrAttributesFile = ".zattrs";

    public static OmeZarrGroup open(String path) {
        return open(Paths.get(path));
    }

    public static OmeZarrGroup open(URI uri) {
        return open(Paths.get(uri.getPath()));
    }

    public static OmeZarrGroup open(Path path) {
        if (Files.exists(path.resolve(ZarrAttributesFile))) {
            return new OmeZarrDefaultGroup(path).readAttributes();
        }

        return new OmeZarrDistributedGroup(path).readAttributes();
    }

    public static OmeZarrGroup open(ExternalZarrStore streamStoreProvider) {
        if (streamStoreProvider.exists(ZarrAttributesFile)) {
            return new OmeZarrDefaultGroup(streamStoreProvider).readAttributes();
        }

        return new OmeZarrDistributedGroup(streamStoreProvider).readAttributes();
    }
}
