package org.aind.omezarr;

import com.bc.zarr.CompressorFactory;
import org.aind.omezarr.zarr.Blosc2Compressor;

public class OmeZarr {
    public static String getVersion() {
        return "Version 4";
    }

    public static boolean enableBlosc2Compressor() {
        CompressorFactory.registerCompressor("blosc", Blosc2Compressor.class);

        return true;
    }
}
