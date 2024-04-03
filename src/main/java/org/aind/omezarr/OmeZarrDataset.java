package org.aind.omezarr;

import org.aind.omezarr.zarr.ExternalZarrStore;
import ucar.ma2.InvalidRangeException;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public interface OmeZarrDataset {
    String getPath();

    void setPath(String path);

    ExternalZarrStore getExternalZarrStore();

    void setExternalZarrStore(ExternalZarrStore externalZarrStore);

    ArrayList<OmeZarrCoordinateTransformation> getCoordinateTransformations();

    OmeZarrMultiscale getMultiscale();

    OmeZarrIndexGenerator getIndexGenerator();

    OmeZarrIndex getShapeIndex();

    OmeZarrIndex getChunksIndex();

    int[] getRawShape();

    int[] getRawChunks();

    OmeZarrPoint getSpatialOrigin(OmeZarrAxisUnit unitType);

    OmeZarrPoint getSpatialExtents(OmeZarrAxisUnit unitType);

    OmeZarrValue getSpatialResolution(OmeZarrAxisUnit unitType);

    OmeZarrReadChunk readChunkForLocation(OmeZarrValue location);

    boolean getIsUnsigned() throws IOException;

    double getMinSpatialResolution();

    boolean isValid();

    short[] readShort() throws IOException, InvalidRangeException;

    short[] readShort(int timeIndex, int channelIndex, int zIndex) throws IOException, InvalidRangeException;

    byte[] readByte(int[] shape, int[] fromPosition) throws IOException, InvalidRangeException;

    short[] readShort(int[] shape, int[] fromPosition) throws IOException, InvalidRangeException;

    short[] readShortAsParallel(int[] shape, int[] fromPosition, int numTasks) throws IOException;
}
