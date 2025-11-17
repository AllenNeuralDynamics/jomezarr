package org.aind.omezarr.zarr;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

import com.sun.jna.NativeLong;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.NativeLongByReference;
import com.sun.jna.ptr.PointerByReference;
import org.blosc.BufferSizes;

/**
 * Class that adds a more Java oriented programming vision to te JNA interface
 *
 * @author aalted
 *
 */
public class MyJBlosc {

    public static final int OVERHEAD = 16;

    public MyJBlosc(){
        init();
    }
    /**
     * Call to the JNA blosc_init()
     */
    public void init() {
        JBlosc2Dll.blosc_init();
    }

    /**
     * Call to the JNA blosc_destroy()
     */
    public void destroy() {
        JBlosc2Dll.blosc_destroy();
    }

    /**
     * Call to the JNA blosc_set_nthreads
     *
     * @param nthreads
     */
    public void setNumThreads(int nthreads) {
        JBlosc2Dll.blosc_set_nthreads(nthreads);
    }

    /**
     * call to the JNA blosc_get_nthreads
     *
     * @return
     */
    public int getNumThreads() {
        return JBlosc2Dll.blosc_get_nthreads();
    }

    /**
     * Call the JNA blosc_list_compressors
     *
     * @return
     */
    public String listCompressors() {
        return JBlosc2Dll.blosc_list_compressors();
    }

    /**
     * Call to the JNA blosc_set_compressor
     *
     * @param compname
     */
    public void setCompressor(String compname) {
        JBlosc2Dll.blosc_set_compressor(compname);
    }

    /**
     * Call to the JNA blosc_get_compressor
     *
     * @return
     */
    public String getCompressor() {
        return JBlosc2Dll.blosc_get_compressor();
    }

    /**
     * Call to the JNA blosc_compname_to_compcode
     *
     * @param compname
     * @return
     */
    public int compnameToCompcode(String compname) {
        return JBlosc2Dll.blosc_compname_to_compcode(compname);
    }

    /**
     * Call to the JNA blosc_compcode_to_compname
     *
     * @param compcode
     * @return
     */
    public String compcodeToCompname(int compcode) {
        PointerByReference ptr = new PointerByReference();
        JBlosc2Dll.blosc_compcode_to_compname(compcode, ptr);
        Pointer p = ptr.getValue();
        return p.getString(0);
    }

    /**
     * Call to the JNA blosc_get_version_string
     *
     * @return
     */
    public String getVersionString() {
        return JBlosc2Dll.blosc_get_version_string();
    }

    /**
     * Call to the JNA blosc_get_complib_info If compname is wrong then
     * unchecked IllegalArgumentException is thrown
     *
     * @param compname
     * @return a 2 elements array: 0 -> complib, 1 -> version
     */
    String[] getComplibInfo(String compname) {
        PointerByReference ptrComplib = new PointerByReference();
        PointerByReference ptrVersion = new PointerByReference();
        int compcode = JBlosc2Dll.blosc_get_complib_info(compname, ptrComplib, ptrVersion);
        if (compcode == -1) {
            throw new IllegalArgumentException();
        }
        String[] result = new String[2];
        result[0] = ptrComplib.getValue().getString(0);
        result[1] = ptrVersion.getValue().getString(0);
        return result;
    }

    /**
     * Call to the JNA blosc_free_resources throws an uncheked RuntimeException
     * if there are problems freeing resources
     */
    public void freeResources() {
        if (JBlosc2Dll.blosc_free_resources() == -1) {
            throw new RuntimeException();
        }
    }

    /**
     * Call to the JNA blosc_get_blocksize method
     *
     * @return
     */
    public int getBlocksize() {
        return JBlosc2Dll.blosc_get_blocksize();
    }

    public BufferSizes cbufferSizes(ByteBuffer cbuffer) {
        NativeLongByReference nbytes = new NativeLongByReference();
        NativeLongByReference cbytes = new NativeLongByReference();
        NativeLongByReference blocksize = new NativeLongByReference();
        JBlosc2Dll.blosc_cbuffer_sizes(cbuffer, nbytes, cbytes, blocksize);
        BufferSizes bs = new BufferSizes(nbytes.getValue().longValue(), cbytes.getValue().longValue(),
                blocksize.getValue().longValue());
        return bs;
    }

    private void checkSizes(long srcLength, long destLength) {
        if (srcLength > (Integer.MAX_VALUE - MyJBlosc.OVERHEAD)) {
            throw new IllegalArgumentException("Source array is too large");
        }
        if (destLength < (srcLength + MyJBlosc.OVERHEAD)) {
            throw new IllegalArgumentException("Dest array is not large enough.");
        }
    }

    private static void checkExit(int w) {
        if (w == 0) {
            throw new RuntimeException("Compressed size larger then dest length");
        }
        if (w == -1) {
            throw new RuntimeException("Error compressing data");
        }
    }

    public int compress(int compressionLevel, int shuffleType, int typeSize, ByteBuffer src, long srcLength,
                        ByteBuffer dest, long destLength) {
        checkSizes(srcLength, destLength);
        src.position(0);
        dest.position(0);
        src.order(ByteOrder.nativeOrder());
        dest.order(ByteOrder.nativeOrder());
        int w = JBlosc2Dll.blosc_compress(compressionLevel, shuffleType, new NativeLong(typeSize),
                new NativeLong(srcLength), src, dest, new NativeLong(destLength));
        checkExit(w);
        return w;
    }

    public int decompress(Buffer src, Buffer dest, long destSize) {
        src.position(0);
        dest.position(0);
        return JBlosc2Dll.blosc_decompress(src, dest, new NativeLong(destSize));
    }

    public static int compressCtx(int compressionLevel, int shuffleType, int typeSize, ByteBuffer src, long srcLength,
                                  ByteBuffer dest, long destLength, String compressorName, int blockSize, int numThreads) {
        src.position(0);
        dest.position(0);
        // src.order(ByteOrder.nativeOrder());
        // dest.order(ByteOrder.nativeOrder());
        int w = JBlosc2Dll.blosc_compress_ctx(compressionLevel, shuffleType, new NativeLong(typeSize),
                new NativeLong(srcLength), src, dest, new NativeLong(destLength), compressorName,
                new NativeLong(blockSize), numThreads);
        checkExit(w);
        return w;
    }

    public static int decompressCtx(Buffer src, Buffer dest, long destSize, int numThreads) {
        System.out.println("Using MyJBlosc");
        src.position(0);
        dest.position(0);
        return JBlosc2Dll.blosc_decompress_ctx(src, dest, new NativeLong(destSize), numThreads);
    }

    public void cbufferMetainfo(Buffer cbuffer, NativeLongByReference typesize, IntByReference flags) {
        JBlosc2Dll.blosc_cbuffer_metainfo(cbuffer, typesize, flags);
    }

    public void cbufferVersions(Buffer cbuffer, IntByReference version, IntByReference versionlz) {
        JBlosc2Dll.blosc_cbuffer_versions(cbuffer, version, versionlz);
    }

    public Buffer cbufferComplib(Buffer cbuffer) {
        return JBlosc2Dll.blosc_cbuffer_complib(cbuffer);
    }

}