package org.aind.omezarr;

import org.aind.omezarr.zarr.ExternalZarrStore;

import java.io.IOException;
import java.nio.file.Path;

public class OmeZarrDefaultGroup implements OmeZarrGroup {
    private OmeZarrAttributes attributes;

    private final Path rootPath;

    private final ExternalZarrStore externalZarrStore;

    @Override
    public Path getRootPath() {
        return rootPath;
    }

    @Override
    public ExternalZarrStore getStore() {
        return externalZarrStore;
    }

    @Override
    public int getDatasetCount() {
        return getDatasetCount(0);
    }

    @Override
    public int getDatasetCount(int multiscaleIdx) {
        return getAttributes().getMultiscales()[multiscaleIdx].getDatasets().size();
    }

    @Override
    public OmeZarrDatasetBase getDataset(int datasetIdx) {
        return getDataset(0, datasetIdx);
    }

    @Override
    public OmeZarrDatasetBase getDataset(int multiscaleIdx, int datasetIdx) {
        return getAttributes().getMultiscales()[multiscaleIdx].getDatasets().get(datasetIdx);
    }

    protected OmeZarrAttributes getAttributes() {
        return attributes;
    }

    protected OmeZarrDefaultGroup(Path rootPath) {
        this.rootPath = rootPath;

        this.externalZarrStore = null;
    }

    protected OmeZarrDefaultGroup(ExternalZarrStore externalZarrStore) {
        this.rootPath = null;

        this.externalZarrStore = externalZarrStore;
    }

    protected OmeZarrDefaultGroup readAttributes() {
        try {
            if (rootPath != null) {
                attributes = OmeZarrAttributes.fromJson(rootPath.resolve(".zattrs"));
            } else if (externalZarrStore != null) {
                attributes = OmeZarrAttributes.fromInputStream(externalZarrStore.getInputStream(".zattrs"));
            }
        } catch (IOException ignored){}

        if (attributes != null) {
            attributes.setOmeZarrGroup(this);
        }

        return this;
    }
}
