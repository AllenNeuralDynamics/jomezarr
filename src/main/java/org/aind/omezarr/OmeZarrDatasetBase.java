package org.aind.omezarr;

import org.aind.omezarr.zarr.ExternalZarrStore;

public abstract class OmeZarrDatasetBase implements OmeZarrDataset {

    private String path;

    private ExternalZarrStore externalZarrStore;

    private OmeZarrIndexGenerator indexGenerator;

    private OmeZarrIndex sizeIndex = null;

    private OmeZarrIndex chunkSizeIndex = null;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public ExternalZarrStore getExternalZarrStore() {
        return externalZarrStore;
    }

    public void setExternalZarrStore(ExternalZarrStore externalZarrStore) {
        this.externalZarrStore = externalZarrStore;
    }

    public OmeZarrIndexGenerator getIndexGenerator() {
        return indexGenerator;
    }

    public void setIndexGenerator(OmeZarrIndexGenerator indexGenerator) {
        this.indexGenerator = indexGenerator;
    }

    public OmeZarrIndex getShapeIndex() {
        if (sizeIndex == null) {
            sizeIndex = getIndexGenerator().createIndex(getRawShape());
        }

        return sizeIndex;
    }

    public OmeZarrIndex getChunksIndex() {
        if (chunkSizeIndex == null) {
            chunkSizeIndex = getIndexGenerator().createIndex(getRawChunks());
        }

        return chunkSizeIndex;
    }
}
