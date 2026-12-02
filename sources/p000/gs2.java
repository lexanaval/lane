package p000;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gs2 {

    /* JADX INFO: renamed from: A */
    public static final byte[] f11707A;

    /* JADX INFO: renamed from: B */
    public static final byte[] f11708B;

    /* JADX INFO: renamed from: C */
    public static final byte[] f11709C;

    /* JADX INFO: renamed from: D */
    public static final String[] f11710D;

    /* JADX INFO: renamed from: E */
    public static final int[] f11711E;

    /* JADX INFO: renamed from: F */
    public static final byte[] f11712F;

    /* JADX INFO: renamed from: G */
    public static final ds2 f11713G;

    /* JADX INFO: renamed from: H */
    public static final ds2[][] f11714H;

    /* JADX INFO: renamed from: I */
    public static final ds2[] f11715I;

    /* JADX INFO: renamed from: J */
    public static final HashMap[] f11716J;

    /* JADX INFO: renamed from: K */
    public static final HashMap[] f11717K;

    /* JADX INFO: renamed from: L */
    public static final Set f11718L;

    /* JADX INFO: renamed from: M */
    public static final HashMap f11719M;

    /* JADX INFO: renamed from: N */
    public static final Charset f11720N;

    /* JADX INFO: renamed from: O */
    public static final byte[] f11721O;

    /* JADX INFO: renamed from: P */
    public static final byte[] f11722P;

    /* JADX INFO: renamed from: n */
    public static final boolean f11723n = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: o */
    public static final int[] f11724o;

    /* JADX INFO: renamed from: p */
    public static final int[] f11725p;

    /* JADX INFO: renamed from: q */
    public static final byte[] f11726q;

    /* JADX INFO: renamed from: r */
    public static final byte[] f11727r;

    /* JADX INFO: renamed from: s */
    public static final byte[] f11728s;

    /* JADX INFO: renamed from: t */
    public static final byte[] f11729t;

    /* JADX INFO: renamed from: u */
    public static final byte[] f11730u;

    /* JADX INFO: renamed from: v */
    public static final byte[] f11731v;

    /* JADX INFO: renamed from: w */
    public static final byte[] f11732w;

    /* JADX INFO: renamed from: x */
    public static final byte[] f11733x;

    /* JADX INFO: renamed from: y */
    public static final byte[] f11734y;

    /* JADX INFO: renamed from: z */
    public static final byte[] f11735z;

    /* JADX INFO: renamed from: a */
    public final FileDescriptor f11736a;

    /* JADX INFO: renamed from: b */
    public final AssetManager.AssetInputStream f11737b;

    /* JADX INFO: renamed from: c */
    public int f11738c;

    /* JADX INFO: renamed from: d */
    public final boolean f11739d;

    /* JADX INFO: renamed from: e */
    public final HashMap[] f11740e;

    /* JADX INFO: renamed from: f */
    public final HashSet f11741f;

    /* JADX INFO: renamed from: g */
    public ByteOrder f11742g;

    /* JADX INFO: renamed from: h */
    public boolean f11743h;

    /* JADX INFO: renamed from: i */
    public int f11744i;

    /* JADX INFO: renamed from: j */
    public int f11745j;

    /* JADX INFO: renamed from: k */
    public int f11746k;

    /* JADX INFO: renamed from: l */
    public int f11747l;

    /* JADX INFO: renamed from: m */
    public cs2 f11748m;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f11724o = new int[]{8, 8, 8};
        f11725p = new int[]{8};
        f11726q = new byte[]{-1, -40, -1};
        f11727r = new byte[]{102, 116, 121, 112};
        f11728s = new byte[]{109, 105, 102, 49};
        f11729t = new byte[]{104, 101, 105, 99};
        f11730u = new byte[]{97, 118, 105, 102};
        f11731v = new byte[]{97, 118, 105, 115};
        f11732w = new byte[]{79, 76, 89, 77, 80, 0};
        f11733x = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f11734y = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f11735z = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        f11707A = new byte[]{82, 73, 70, 70};
        f11708B = new byte[]{87, 69, 66, 80};
        f11709C = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f11710D = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f11711E = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f11712F = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        ds2[] ds2VarArr = {new ds2(254, "NewSubfileType", 4), new ds2(255, "SubfileType", 4), new ds2("ImageWidth", 256, 3, 4), new ds2("ImageLength", 257, 3, 4), new ds2(258, "BitsPerSample", 3), new ds2(259, "Compression", 3), new ds2(262, "PhotometricInterpretation", 3), new ds2(270, "ImageDescription", 2), new ds2(271, "Make", 2), new ds2(272, "Model", 2), new ds2("StripOffsets", 273, 3, 4), new ds2(274, "Orientation", 3), new ds2(277, "SamplesPerPixel", 3), new ds2("RowsPerStrip", 278, 3, 4), new ds2("StripByteCounts", 279, 3, 4), new ds2(282, "XResolution", 5), new ds2(283, "YResolution", 5), new ds2(284, "PlanarConfiguration", 3), new ds2(296, "ResolutionUnit", 3), new ds2(301, "TransferFunction", 3), new ds2(305, "Software", 2), new ds2(306, "DateTime", 2), new ds2(315, "Artist", 2), new ds2(318, "WhitePoint", 5), new ds2(319, "PrimaryChromaticities", 5), new ds2(330, "SubIFDPointer", 4), new ds2(513, "JPEGInterchangeFormat", 4), new ds2(514, "JPEGInterchangeFormatLength", 4), new ds2(529, "YCbCrCoefficients", 5), new ds2(530, "YCbCrSubSampling", 3), new ds2(531, "YCbCrPositioning", 3), new ds2(532, "ReferenceBlackWhite", 5), new ds2(33432, "Copyright", 2), new ds2(34665, "ExifIFDPointer", 4), new ds2(34853, "GPSInfoIFDPointer", 4), new ds2(4, "SensorTopBorder", 4), new ds2(5, "SensorLeftBorder", 4), new ds2(6, "SensorBottomBorder", 4), new ds2(7, "SensorRightBorder", 4), new ds2(23, "ISO", 3), new ds2(46, "JpgFromRaw", 7), new ds2(700, "Xmp", 1)};
        ds2[] ds2VarArr2 = {new ds2(33434, "ExposureTime", 5), new ds2(33437, "FNumber", 5), new ds2(34850, "ExposureProgram", 3), new ds2(34852, "SpectralSensitivity", 2), new ds2(34855, "PhotographicSensitivity", 3), new ds2(34856, "OECF", 7), new ds2(34864, "SensitivityType", 3), new ds2(34865, "StandardOutputSensitivity", 4), new ds2(34866, "RecommendedExposureIndex", 4), new ds2(34867, "ISOSpeed", 4), new ds2(34868, "ISOSpeedLatitudeyyy", 4), new ds2(34869, "ISOSpeedLatitudezzz", 4), new ds2(36864, "ExifVersion", 2), new ds2(36867, "DateTimeOriginal", 2), new ds2(36868, "DateTimeDigitized", 2), new ds2(36880, "OffsetTime", 2), new ds2(36881, "OffsetTimeOriginal", 2), new ds2(36882, "OffsetTimeDigitized", 2), new ds2(37121, "ComponentsConfiguration", 7), new ds2(37122, "CompressedBitsPerPixel", 5), new ds2(37377, "ShutterSpeedValue", 10), new ds2(37378, "ApertureValue", 5), new ds2(37379, "BrightnessValue", 10), new ds2(37380, "ExposureBiasValue", 10), new ds2(37381, "MaxApertureValue", 5), new ds2(37382, "SubjectDistance", 5), new ds2(37383, "MeteringMode", 3), new ds2(37384, "LightSource", 3), new ds2(37385, "Flash", 3), new ds2(37386, "FocalLength", 5), new ds2(37396, "SubjectArea", 3), new ds2(37500, "MakerNote", 7), new ds2(37510, "UserComment", 7), new ds2(37520, "SubSecTime", 2), new ds2(37521, "SubSecTimeOriginal", 2), new ds2(37522, "SubSecTimeDigitized", 2), new ds2(40960, "FlashpixVersion", 7), new ds2(40961, "ColorSpace", 3), new ds2("PixelXDimension", 40962, 3, 4), new ds2("PixelYDimension", 40963, 3, 4), new ds2(40964, "RelatedSoundFile", 2), new ds2(40965, "InteroperabilityIFDPointer", 4), new ds2(41483, "FlashEnergy", 5), new ds2(41484, "SpatialFrequencyResponse", 7), new ds2(41486, "FocalPlaneXResolution", 5), new ds2(41487, "FocalPlaneYResolution", 5), new ds2(41488, "FocalPlaneResolutionUnit", 3), new ds2(41492, "SubjectLocation", 3), new ds2(41493, "ExposureIndex", 5), new ds2(41495, "SensingMethod", 3), new ds2(41728, "FileSource", 7), new ds2(41729, "SceneType", 7), new ds2(41730, "CFAPattern", 7), new ds2(41985, "CustomRendered", 3), new ds2(41986, "ExposureMode", 3), new ds2(41987, "WhiteBalance", 3), new ds2(41988, "DigitalZoomRatio", 5), new ds2(41989, "FocalLengthIn35mmFilm", 3), new ds2(41990, "SceneCaptureType", 3), new ds2(41991, "GainControl", 3), new ds2(41992, "Contrast", 3), new ds2(41993, "Saturation", 3), new ds2(41994, "Sharpness", 3), new ds2(41995, "DeviceSettingDescription", 7), new ds2(41996, "SubjectDistanceRange", 3), new ds2(42016, "ImageUniqueID", 2), new ds2(42032, "CameraOwnerName", 2), new ds2(42033, "BodySerialNumber", 2), new ds2(42034, "LensSpecification", 5), new ds2(42035, "LensMake", 2), new ds2(42036, "LensModel", 2), new ds2(42240, "Gamma", 5), new ds2(50706, "DNGVersion", 1), new ds2("DefaultCropSize", 50720, 3, 4)};
        ds2[] ds2VarArr3 = {new ds2(0, "GPSVersionID", 1), new ds2(1, "GPSLatitudeRef", 2), new ds2("GPSLatitude", 2, 5, 10), new ds2(3, "GPSLongitudeRef", 2), new ds2("GPSLongitude", 4, 5, 10), new ds2(5, "GPSAltitudeRef", 1), new ds2(6, "GPSAltitude", 5), new ds2(7, "GPSTimeStamp", 5), new ds2(8, "GPSSatellites", 2), new ds2(9, "GPSStatus", 2), new ds2(10, "GPSMeasureMode", 2), new ds2(11, "GPSDOP", 5), new ds2(12, "GPSSpeedRef", 2), new ds2(13, "GPSSpeed", 5), new ds2(14, "GPSTrackRef", 2), new ds2(15, "GPSTrack", 5), new ds2(16, "GPSImgDirectionRef", 2), new ds2(17, "GPSImgDirection", 5), new ds2(18, "GPSMapDatum", 2), new ds2(19, "GPSDestLatitudeRef", 2), new ds2(20, "GPSDestLatitude", 5), new ds2(21, "GPSDestLongitudeRef", 2), new ds2(22, "GPSDestLongitude", 5), new ds2(23, "GPSDestBearingRef", 2), new ds2(24, "GPSDestBearing", 5), new ds2(25, "GPSDestDistanceRef", 2), new ds2(26, "GPSDestDistance", 5), new ds2(27, "GPSProcessingMethod", 7), new ds2(28, "GPSAreaInformation", 7), new ds2(29, "GPSDateStamp", 2), new ds2(30, "GPSDifferential", 3), new ds2(31, "GPSHPositioningError", 5)};
        ds2[] ds2VarArr4 = {new ds2(1, "InteroperabilityIndex", 2)};
        ds2[] ds2VarArr5 = {new ds2(254, "NewSubfileType", 4), new ds2(255, "SubfileType", 4), new ds2("ThumbnailImageWidth", 256, 3, 4), new ds2("ThumbnailImageLength", 257, 3, 4), new ds2(258, "BitsPerSample", 3), new ds2(259, "Compression", 3), new ds2(262, "PhotometricInterpretation", 3), new ds2(270, "ImageDescription", 2), new ds2(271, "Make", 2), new ds2(272, "Model", 2), new ds2("StripOffsets", 273, 3, 4), new ds2(274, "ThumbnailOrientation", 3), new ds2(277, "SamplesPerPixel", 3), new ds2("RowsPerStrip", 278, 3, 4), new ds2("StripByteCounts", 279, 3, 4), new ds2(282, "XResolution", 5), new ds2(283, "YResolution", 5), new ds2(284, "PlanarConfiguration", 3), new ds2(296, "ResolutionUnit", 3), new ds2(301, "TransferFunction", 3), new ds2(305, "Software", 2), new ds2(306, "DateTime", 2), new ds2(315, "Artist", 2), new ds2(318, "WhitePoint", 5), new ds2(319, "PrimaryChromaticities", 5), new ds2(330, "SubIFDPointer", 4), new ds2(513, "JPEGInterchangeFormat", 4), new ds2(514, "JPEGInterchangeFormatLength", 4), new ds2(529, "YCbCrCoefficients", 5), new ds2(530, "YCbCrSubSampling", 3), new ds2(531, "YCbCrPositioning", 3), new ds2(532, "ReferenceBlackWhite", 5), new ds2(33432, "Copyright", 2), new ds2(34665, "ExifIFDPointer", 4), new ds2(34853, "GPSInfoIFDPointer", 4), new ds2(50706, "DNGVersion", 1), new ds2("DefaultCropSize", 50720, 3, 4)};
        f11713G = new ds2(273, "StripOffsets", 3);
        f11714H = new ds2[][]{ds2VarArr, ds2VarArr2, ds2VarArr3, ds2VarArr4, ds2VarArr5, ds2VarArr, new ds2[]{new ds2(256, "ThumbnailImage", 7), new ds2(8224, "CameraSettingsIFDPointer", 4), new ds2(8256, "ImageProcessingIFDPointer", 4)}, new ds2[]{new ds2(257, "PreviewImageStart", 4), new ds2(258, "PreviewImageLength", 4)}, new ds2[]{new ds2(4371, "AspectFrame", 3)}, new ds2[]{new ds2(55, "ColorSpace", 3)}};
        f11715I = new ds2[]{new ds2(330, "SubIFDPointer", 4), new ds2(34665, "ExifIFDPointer", 4), new ds2(34853, "GPSInfoIFDPointer", 4), new ds2(40965, "InteroperabilityIFDPointer", 4), new ds2(8224, "CameraSettingsIFDPointer", 1), new ds2(8256, "ImageProcessingIFDPointer", 1)};
        f11716J = new HashMap[10];
        f11717K = new HashMap[10];
        f11718L = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f11719M = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f11720N = charsetForName;
        f11721O = "Exif\u0000\u0000".getBytes(charsetForName);
        f11722P = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            ds2[][] ds2VarArr6 = f11714H;
            if (i >= ds2VarArr6.length) {
                HashMap map = f11719M;
                ds2[] ds2VarArr7 = f11715I;
                map.put(Integer.valueOf(ds2VarArr7[0].f6613a), 5);
                map.put(Integer.valueOf(ds2VarArr7[1].f6613a), 1);
                map.put(Integer.valueOf(ds2VarArr7[2].f6613a), 2);
                map.put(Integer.valueOf(ds2VarArr7[3].f6613a), 3);
                map.put(Integer.valueOf(ds2VarArr7[4].f6613a), 7);
                map.put(Integer.valueOf(ds2VarArr7[5].f6613a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f11716J[i] = new HashMap();
            f11717K[i] = new HashMap();
            for (ds2 ds2Var : ds2VarArr6[i]) {
                f11716J[i].put(Integer.valueOf(ds2Var.f6613a), ds2Var);
                f11717K[i].put(ds2Var.f6614b, ds2Var);
            }
            i++;
        }
    }

    public gs2(InputStream inputStream) throws IOException {
        ds2[][] ds2VarArr = f11714H;
        this.f11740e = new HashMap[ds2VarArr.length];
        this.f11741f = new HashSet(ds2VarArr.length);
        this.f11742g = ByteOrder.BIG_ENDIAN;
        this.f11739d = false;
        boolean z = inputStream instanceof AssetManager.AssetInputStream;
        boolean z2 = f11723n;
        if (z) {
            this.f11737b = (AssetManager.AssetInputStream) inputStream;
            this.f11736a = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.f11737b = null;
                this.f11736a = fileInputStream.getFD();
            } catch (Exception unused) {
                if (z2) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.f11737b = null;
                this.f11736a = null;
            }
        } else {
            this.f11737b = null;
            this.f11736a = null;
        }
        boolean z3 = this.f11739d;
        for (int i = 0; i < ds2VarArr.length; i++) {
            try {
                try {
                    this.f11740e[i] = new HashMap();
                } catch (IOException | UnsupportedOperationException e) {
                    if (z2) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    m4267a();
                    if (!z2) {
                        return;
                    }
                }
            } catch (Throwable th) {
                m4267a();
                if (z2) {
                    m4284r();
                }
                throw th;
            }
        }
        if (!z3) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f11738c = m4272f(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i2 = this.f11738c;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            bs2 bs2Var = new bs2(inputStream);
            int i3 = this.f11738c;
            if (i3 == 4) {
                m4271e(bs2Var, 0, 0);
            } else if (i3 == 13) {
                m4274h(bs2Var);
            } else if (i3 == 9) {
                m4275i(bs2Var);
            } else if (i3 == 14) {
                m4280n(bs2Var);
            }
        } else {
            fs2 fs2Var = new fs2(inputStream);
            if (z3) {
                if (!m4279m(fs2Var)) {
                    m4267a();
                    if (!z2) {
                        return;
                    }
                }
                m4284r();
            }
            int i4 = this.f11738c;
            if (i4 == 12 || i4 == 15) {
                m4270d(fs2Var, i4);
            } else if (i4 == 7) {
                m4273g(fs2Var);
            } else if (i4 == 10) {
                m4278l(fs2Var);
            } else {
                m4276j(fs2Var);
            }
            fs2Var.m3647g(this.f11744i);
            m4288w(fs2Var);
        }
        m4267a();
        if (!z2) {
            return;
        }
        m4284r();
    }

    /* JADX INFO: renamed from: s */
    public static ByteOrder m4266s(bs2 bs2Var) throws IOException {
        short s = bs2Var.readShort();
        boolean z = f11723n;
        if (s == 18761) {
            if (z) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s != 19789) {
            bf2.m1144o(Integer.toHexString(s), "Invalid byte order: ");
            return null;
        }
        if (z) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public final void m4267a() {
        String strM4268b = m4268b("DateTimeOriginal");
        HashMap[] mapArr = this.f11740e;
        if (strM4268b != null && m4268b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strM4268b.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(f11720N);
            map.put("DateTime", new cs2(bytes, 2, bytes.length));
        }
        if (m4268b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", cs2.m2091a(0L, this.f11742g));
        }
        if (m4268b("ImageLength") == null) {
            mapArr[0].put("ImageLength", cs2.m2091a(0L, this.f11742g));
        }
        if (m4268b("Orientation") == null) {
            mapArr[0].put("Orientation", cs2.m2091a(0L, this.f11742g));
        }
        if (m4268b("LightSource") == null) {
            mapArr[1].put("LightSource", cs2.m2091a(0L, this.f11742g));
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m4268b(String str) {
        cs2 cs2VarM4269c = m4269c(str);
        if (cs2VarM4269c != null) {
            int i = cs2VarM4269c.f5031a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                es2[] es2VarArr = (es2[]) cs2VarM4269c.m2097g(this.f11742g);
                if (es2VarArr == null || es2VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(es2VarArr));
                    return null;
                }
                es2 es2Var = es2VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (es2Var.f8329a / es2Var.f8330b));
                es2 es2Var2 = es2VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (es2Var2.f8329a / es2Var2.f8330b));
                es2 es2Var3 = es2VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (es2Var3.f8329a / es2Var3.f8330b)));
            }
            if (!f11718L.contains(str)) {
                return cs2VarM4269c.m2096f(this.f11742g);
            }
            try {
                return Double.toString(cs2VarM4269c.m2094d(this.f11742g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final cs2 m4269c(String str) {
        cs2 cs2Var;
        int i;
        cs2 cs2Var2;
        if ("ISOSpeedRatings".equals(str)) {
            if (f11723n) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.f11738c) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (cs2Var2 = this.f11748m) != null)) {
            return cs2Var2;
        }
        for (int i2 = 0; i2 < f11714H.length; i2++) {
            cs2 cs2Var3 = (cs2) this.f11740e[i2].get(str);
            if (cs2Var3 != null) {
                return cs2Var3;
            }
        }
        if (!"Xmp".equals(str) || (cs2Var = this.f11748m) == null) {
            return null;
        }
        return cs2Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m4270d(fs2 fs2Var, int i) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 28) {
            px7.m8575l("Reading EXIF from HEIC files is supported from SDK 28 and above");
            return;
        }
        if (i == 15 && i3 < 31) {
            px7.m8575l("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new as2(fs2Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f11740e;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", cs2.m2093c(Integer.parseInt(strExtractMetadata), this.f11742g));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", cs2.m2093c(Integer.parseInt(strExtractMetadata3), this.f11742g));
                }
                if (strExtractMetadata2 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata2);
                    if (i4 == 90) {
                        i2 = 6;
                    } else if (i4 != 180) {
                        i2 = i4 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", cs2.m2093c(i2, this.f11742g));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i5 = Integer.parseInt(strExtractMetadata4);
                    int i6 = Integer.parseInt(strExtractMetadata5);
                    if (i6 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fs2Var.m3647g(i5);
                    byte[] bArr = new byte[6];
                    fs2Var.readFully(bArr);
                    int i7 = i5 + 6;
                    int i8 = i6 - 6;
                    if (!Arrays.equals(bArr, f11721O)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i8];
                    fs2Var.readFully(bArr2);
                    this.f11744i = i7;
                    m4285t(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i9 = Integer.parseInt(strExtractMetadata8);
                    int i10 = Integer.parseInt(strExtractMetadata9);
                    long j = i9;
                    fs2Var.m3647g(j);
                    byte[] bArr3 = new byte[i10];
                    fs2Var.readFully(bArr3);
                    this.f11748m = new cs2(j, bArr3, 1, i10);
                }
                if (f11723n) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
                throw th;
            } catch (IOException unused2) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ae A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d A[LOOP:0: B:10:0x0034->B:55:0x015d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a3. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a6. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1067)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: e */
    public final void m4271e(p000.bs2 r23, int r24, int r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.gs2.m4271e(bs2, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0195  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX INFO: renamed from: f */
    public final int m4272f(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        bs2 bs2Var;
        int i2;
        bs2 bs2Var2;
        int i3;
        int i4;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr2 = f11726q;
            if (i5 >= bArr2.length) {
                return 4;
            }
            if (bArr[i5] != bArr2[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    if (bArr[i6] != bytes[i6]) {
                        bs2 bs2Var3 = null;
                        try {
                            bs2Var = new bs2(bArr);
                            try {
                                try {
                                    long j2 = bs2Var.readInt();
                                    byte[] bArr3 = new byte[4];
                                    bs2Var.readFully(bArr3);
                                    if (Arrays.equals(bArr3, f11727r)) {
                                        if (j2 == 1) {
                                            j2 = bs2Var.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                                bs2Var.close();
                                                i = 0;
                                                i2 = 0;
                                            }
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > 5000) {
                                            j2 = 5000;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 < 8) {
                                            bs2Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j4 = 0;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            while (true) {
                                                if (j4 < j3 / 4) {
                                                    try {
                                                        bs2Var.readFully(bArr4);
                                                        if (j4 != 1) {
                                                            i = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, f11728s)) {
                                                                    z = true;
                                                                } else if (Arrays.equals(bArr4, f11729t)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, f11730u) || Arrays.equals(bArr4, f11731v)) {
                                                                    z3 = true;
                                                                }
                                                                if (!z) {
                                                                    continue;
                                                                } else if (z2) {
                                                                    bs2Var.close();
                                                                    i2 = 12;
                                                                } else if (z3) {
                                                                    bs2Var.close();
                                                                    i2 = 15;
                                                                }
                                                            } catch (Exception e) {
                                                                e = e;
                                                                if (f11723n) {
                                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                                }
                                                                if (bs2Var != null) {
                                                                    bs2Var.close();
                                                                }
                                                                i2 = i;
                                                            }
                                                        }
                                                        j4++;
                                                    } catch (EOFException unused) {
                                                        i = 0;
                                                        bs2Var.close();
                                                        i2 = i;
                                                    }
                                                }
                                                i = 0;
                                                bs2Var.close();
                                                i2 = i;
                                            }
                                        }
                                    } else {
                                        bs2Var.close();
                                        i = 0;
                                        i2 = 0;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bs2Var3 = bs2Var;
                                    if (bs2Var3 != null) {
                                        bs2Var3.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                i = 0;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                            bs2Var = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bs2Var3 != null) {
                                bs2Var3.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        try {
                            bs2Var2 = new bs2(bArr);
                            try {
                                ByteOrder byteOrderM4266s = m4266s(bs2Var2);
                                this.f11742g = byteOrderM4266s;
                                bs2Var2.f3195k = byteOrderM4266s;
                                short s = bs2Var2.readShort();
                                i3 = (s == 20306 || s == 21330) ? 1 : i;
                                bs2Var2.close();
                            } catch (Exception unused2) {
                                if (bs2Var2 != null) {
                                    bs2Var2.close();
                                }
                                i3 = i;
                            } catch (Throwable th3) {
                                th = th3;
                                bs2Var3 = bs2Var2;
                                if (bs2Var3 != null) {
                                    bs2Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            bs2Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        try {
                            bs2 bs2Var4 = new bs2(bArr);
                            try {
                                ByteOrder byteOrderM4266s2 = m4266s(bs2Var4);
                                this.f11742g = byteOrderM4266s2;
                                bs2Var4.f3195k = byteOrderM4266s2;
                                i4 = bs2Var4.readShort() != 85 ? i : 1;
                                bs2Var4.close();
                            } catch (Exception unused4) {
                                bs2Var3 = bs2Var4;
                                if (bs2Var3 != null) {
                                    bs2Var3.close();
                                }
                                i4 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                bs2Var3 = bs2Var4;
                                if (bs2Var3 != null) {
                                    bs2Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i4 != 0) {
                            return 10;
                        }
                        int i7 = i;
                        while (true) {
                            byte[] bArr5 = f11734y;
                            if (i7 >= bArr5.length) {
                                return 13;
                            }
                            if (bArr[i7] != bArr5[i7]) {
                                int i8 = i;
                                while (true) {
                                    byte[] bArr6 = f11707A;
                                    if (i8 >= bArr6.length) {
                                        int i9 = i;
                                        while (true) {
                                            byte[] bArr7 = f11708B;
                                            if (i9 >= bArr7.length) {
                                                return 14;
                                            }
                                            if (bArr[bArr6.length + i9 + 4] != bArr7[i9]) {
                                                break;
                                            }
                                            i9++;
                                        }
                                    } else {
                                        if (bArr[i8] != bArr6[i8]) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                return i;
                            }
                            i7++;
                        }
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4273g(fs2 fs2Var) throws IOException {
        int i;
        int i2;
        m4276j(fs2Var);
        HashMap[] mapArr = this.f11740e;
        cs2 cs2Var = (cs2) mapArr[1].get("MakerNote");
        if (cs2Var != null) {
            fs2 fs2Var2 = new fs2(cs2Var.f5034d);
            fs2Var2.f3195k = this.f11742g;
            byte[] bArr = f11732w;
            byte[] bArr2 = new byte[bArr.length];
            fs2Var2.readFully(bArr2);
            fs2Var2.m3647g(0L);
            byte[] bArr3 = f11733x;
            byte[] bArr4 = new byte[bArr3.length];
            fs2Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fs2Var2.m3647g(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fs2Var2.m3647g(12L);
            }
            m4286u(fs2Var2, 6);
            cs2 cs2Var2 = (cs2) mapArr[7].get("PreviewImageStart");
            cs2 cs2Var3 = (cs2) mapArr[7].get("PreviewImageLength");
            if (cs2Var2 != null && cs2Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", cs2Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", cs2Var3);
            }
            cs2 cs2Var4 = (cs2) mapArr[8].get("AspectFrame");
            if (cs2Var4 != null) {
                int[] iArr = (int[]) cs2Var4.m2097g(this.f11742g);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                cs2 cs2VarM2093c = cs2.m2093c(i5, this.f11742g);
                cs2 cs2VarM2093c2 = cs2.m2093c(i6, this.f11742g);
                mapArr[0].put("ImageWidth", cs2VarM2093c);
                mapArr[0].put("ImageLength", cs2VarM2093c2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4274h(bs2 bs2Var) throws IOException {
        if (f11723n) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bs2Var);
        }
        bs2Var.f3195k = ByteOrder.BIG_ENDIAN;
        int i = bs2Var.f3194j;
        bs2Var.m1315f(f11734y.length);
        boolean z = false;
        boolean z2 = false;
        while (true) {
            if (z && z2) {
                return;
            }
            try {
                int i2 = bs2Var.readInt();
                int i3 = bs2Var.readInt();
                int i4 = bs2Var.f3194j;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    return;
                }
                if (i3 == 1700284774 && !z) {
                    this.f11744i = i6;
                    byte[] bArr = new byte[i2];
                    bs2Var.readFully(bArr);
                    int i7 = bs2Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    m4285t(0, bArr);
                    m4291z();
                    m4288w(new bs2(bArr));
                    z = true;
                } else if (i3 == 1767135348 && !z2) {
                    byte[] bArr2 = f11735z;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bs2Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = bs2Var.f3194j - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            bs2Var.readFully(bArr4);
                            this.f11748m = new cs2(i8, bArr4, 1, i9);
                            z2 = true;
                        }
                    }
                }
                bs2Var.m1315f(i5 - bs2Var.f3194j);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4275i(bs2 bs2Var) throws IOException {
        boolean z = f11723n;
        if (z) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bs2Var);
        }
        bs2Var.m1315f(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bs2Var.readFully(bArr);
        bs2Var.readFully(bArr2);
        bs2Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        bs2Var.m1315f(i - bs2Var.f3194j);
        bs2Var.readFully(bArr4);
        m4271e(new bs2(bArr4), i, 5);
        bs2Var.m1315f(i3 - bs2Var.f3194j);
        bs2Var.f3195k = ByteOrder.BIG_ENDIAN;
        int i4 = bs2Var.readInt();
        if (z) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = bs2Var.readUnsignedShort();
            int unsignedShort2 = bs2Var.readUnsignedShort();
            if (unsignedShort == f11713G.f6613a) {
                short s = bs2Var.readShort();
                short s2 = bs2Var.readShort();
                cs2 cs2VarM2093c = cs2.m2093c(s, this.f11742g);
                cs2 cs2VarM2093c2 = cs2.m2093c(s2, this.f11742g);
                HashMap[] mapArr = this.f11740e;
                mapArr[0].put("ImageLength", cs2VarM2093c);
                mapArr[0].put("ImageWidth", cs2VarM2093c2);
                if (z) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s) + ", width: " + ((int) s2));
                    return;
                }
                return;
            }
            bs2Var.m1315f(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4276j(fs2 fs2Var) throws IOException {
        m4283q(fs2Var);
        m4286u(fs2Var, 0);
        m4290y(fs2Var, 0);
        m4290y(fs2Var, 5);
        m4290y(fs2Var, 4);
        m4291z();
        if (this.f11738c == 8) {
            HashMap[] mapArr = this.f11740e;
            cs2 cs2Var = (cs2) mapArr[1].get("MakerNote");
            if (cs2Var != null) {
                fs2 fs2Var2 = new fs2(cs2Var.f5034d);
                fs2Var2.f3195k = this.f11742g;
                fs2Var2.m1315f(6);
                m4286u(fs2Var2, 9);
                cs2 cs2Var2 = (cs2) mapArr[9].get("ColorSpace");
                if (cs2Var2 != null) {
                    mapArr[1].put("ColorSpace", cs2Var2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m4277k() {
        int iM2095e;
        cs2 cs2VarM4269c = m4269c("Orientation");
        if (cs2VarM4269c != null) {
            try {
                iM2095e = cs2VarM4269c.m2095e(this.f11742g);
            } catch (NumberFormatException unused) {
                iM2095e = 1;
            }
        } else {
            iM2095e = 1;
        }
        switch (iM2095e) {
            case 3:
            case 4:
                return 180;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return 270;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return 90;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4278l(fs2 fs2Var) throws IOException {
        if (f11723n) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fs2Var);
        }
        m4276j(fs2Var);
        HashMap[] mapArr = this.f11740e;
        cs2 cs2Var = (cs2) mapArr[0].get("JpgFromRaw");
        if (cs2Var != null) {
            m4271e(new bs2(cs2Var.f5034d), (int) cs2Var.f5033c, 5);
        }
        cs2 cs2Var2 = (cs2) mapArr[0].get("ISO");
        cs2 cs2Var3 = (cs2) mapArr[1].get("PhotographicSensitivity");
        if (cs2Var2 == null || cs2Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cs2Var2);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m4279m(fs2 fs2Var) throws IOException {
        byte[] bArr = f11721O;
        byte[] bArr2 = new byte[bArr.length];
        fs2Var.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i = 0;
        while (true) {
            if (i == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length << 1);
            }
            int i2 = fs2Var.f3193i.read(bArrCopyOf, i, bArrCopyOf.length - i);
            if (i2 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
                this.f11744i = bArr.length;
                m4285t(0, bArrCopyOf2);
                return true;
            }
            i += i2;
            fs2Var.f3194j += i2;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m4280n(bs2 bs2Var) throws IOException {
        if (f11723n) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bs2Var);
        }
        bs2Var.f3195k = ByteOrder.LITTLE_ENDIAN;
        bs2Var.m1315f(f11707A.length);
        int i = bs2Var.readInt() + 8;
        byte[] bArr = f11708B;
        bs2Var.m1315f(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bs2Var.readFully(bArr2);
                int i2 = bs2Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(f11709C, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    bs2Var.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f11721O;
                    if (r00.m9092i0(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.f11744i = i3;
                    m4285t(0, bArrCopyOfRange);
                    m4288w(new bs2(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bs2Var.m1315f(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m4281o(bs2 bs2Var, HashMap map) throws IOException {
        cs2 cs2Var = (cs2) map.get("JPEGInterchangeFormat");
        cs2 cs2Var2 = (cs2) map.get("JPEGInterchangeFormatLength");
        if (cs2Var == null || cs2Var2 == null) {
            return;
        }
        int iM2095e = cs2Var.m2095e(this.f11742g);
        int iM2095e2 = cs2Var2.m2095e(this.f11742g);
        if (this.f11738c == 7) {
            iM2095e += this.f11745j;
        }
        if (iM2095e > 0 && iM2095e2 > 0 && this.f11737b == null && this.f11736a == null) {
            bs2Var.m1315f(iM2095e);
            bs2Var.readFully(new byte[iM2095e2]);
        }
        if (f11723n) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM2095e + ", length: " + iM2095e2);
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m4282p(HashMap map) {
        cs2 cs2Var = (cs2) map.get("ImageLength");
        cs2 cs2Var2 = (cs2) map.get("ImageWidth");
        if (cs2Var == null || cs2Var2 == null) {
            return false;
        }
        return cs2Var.m2095e(this.f11742g) <= 512 && cs2Var2.m2095e(this.f11742g) <= 512;
    }

    /* JADX INFO: renamed from: q */
    public final void m4283q(fs2 fs2Var) throws IOException {
        ByteOrder byteOrderM4266s = m4266s(fs2Var);
        this.f11742g = byteOrderM4266s;
        fs2Var.f3195k = byteOrderM4266s;
        int unsignedShort = fs2Var.readUnsignedShort();
        int i = this.f11738c;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            bf2.m1144o(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = fs2Var.readInt();
        if (i2 < 8) {
            bf2.m1141l(ov6.m8185m(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            fs2Var.m1315f(i3);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m4284r() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.f11740e;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbM10175r = tc5.m10175r(i, "The size of tag group[", "]: ");
            sbM10175r.append(mapArr[i].size());
            Log.d("ExifInterface", sbM10175r.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                cs2 cs2Var = (cs2) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + cs2Var.toString() + ", tagValue: '" + cs2Var.m2096f(this.f11742g) + "'");
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m4285t(int i, byte[] bArr) throws IOException {
        fs2 fs2Var = new fs2(bArr);
        m4283q(fs2Var);
        m4286u(fs2Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:103:0x0218  */
    /* JADX WARN: Code duplicated, block: B:104:0x0224  */
    /* JADX WARN: Code duplicated, block: B:106:0x022b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x0285  */
    /* JADX WARN: Code duplicated, block: B:120:0x0289  */
    /* JADX WARN: Code duplicated, block: B:122:0x0291  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:127:0x02db  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:141:0x0318  */
    /* JADX WARN: Code duplicated, block: B:168:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0145  */
    /* JADX WARN: Code duplicated, block: B:66:0x014c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152  */
    /* JADX WARN: Code duplicated, block: B:70:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:76:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x017f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0183  */
    /* JADX WARN: Code duplicated, block: B:80:0x0186  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x0202  */
    /* JADX WARN: Code duplicated, block: B:97:0x0206  */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x0291, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0158, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x01dd, please report this as an issue */
    /* JADX INFO: renamed from: u */
    public final void m4286u(fs2 fs2Var, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        int unsignedShort;
        long j5;
        String strM7221i;
        int i3;
        int i4 = fs2Var.f3194j;
        int i5 = fs2Var.f3197m;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.f11741f;
        hashSet2.add(numValueOf);
        short s = fs2Var.readShort();
        boolean z2 = f11723n;
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s));
        }
        if (s > 0) {
            short s2 = 0;
            while (true) {
                mapArr = this.f11740e;
                if (s2 >= s) {
                    break;
                }
                int unsignedShort2 = fs2Var.readUnsignedShort();
                int unsignedShort3 = fs2Var.readUnsignedShort();
                int i6 = fs2Var.readInt();
                long j6 = ((long) fs2Var.f3194j) + 4;
                short s3 = s;
                ds2 ds2Var = (ds2) f11716J[i].get(Integer.valueOf(unsignedShort2));
                if (z2) {
                    Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), ds2Var != null ? ds2Var.f6614b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
                }
                if (ds2Var != null) {
                    if (unsignedShort3 > 0) {
                        int[] iArr = f11711E;
                        if (unsignedShort3 < iArr.length) {
                            byte b = ds2Var.f6615c;
                            if (b == 7 || unsignedShort3 == 7 || b == unsignedShort3 || (i2 = ds2Var.f6616d) == unsignedShort3 || (((b == 4 || i2 == 4) && unsignedShort3 == 3) || (((b == 9 || i2 == 9) && unsignedShort3 == 8) || ((b == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                                if (unsignedShort3 == 7) {
                                    unsignedShort3 = b;
                                }
                                j = j6;
                                j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                                if (j2 < 0 || j2 > 2147483647L) {
                                    if (z2 != 0) {
                                        Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i6);
                                    }
                                    z = false;
                                } else {
                                    z = true;
                                }
                            } else if (z2 != 0) {
                                Log.d("ExifInterface", "Skip the tag entry since data format (" + f11710D[unsignedShort3] + ") is unexpected for tag: " + ds2Var.f6614b);
                            }
                        }
                        j3 = j;
                        if (z) {
                            if (j2 > 4) {
                                i3 = fs2Var.readInt();
                                if (z2 != 0) {
                                    Log.d("ExifInterface", "seek to data offset: " + i3);
                                }
                                if (this.f11738c == 7) {
                                    if ("MakerNote".equals(ds2Var.f6614b)) {
                                        this.f11745j = i3;
                                    } else if (i != 6 && "ThumbnailImage".equals(ds2Var.f6614b)) {
                                        this.f11746k = i3;
                                        this.f11747l = i6;
                                        cs2 cs2VarM2093c = cs2.m2093c(6, this.f11742g);
                                        cs2 cs2VarM2091a = cs2.m2091a(this.f11746k, this.f11742g);
                                        cs2 cs2VarM2091a2 = cs2.m2091a(this.f11747l, this.f11742g);
                                        mapArr[4].put("Compression", cs2VarM2093c);
                                        mapArr[4].put("JPEGInterchangeFormat", cs2VarM2091a);
                                        mapArr[4].put("JPEGInterchangeFormatLength", cs2VarM2091a2);
                                    }
                                }
                                fs2Var.m3647g(i3);
                            } else {
                                j3 = j3;
                                unsignedShort2 = unsignedShort2;
                                ds2Var = ds2Var;
                            }
                            num = (Integer) f11719M.get(Integer.valueOf(unsignedShort2));
                            if (z2 != 0) {
                                Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                            }
                            if (num != null) {
                                if (unsignedShort3 != 3) {
                                    if (unsignedShort3 == 4) {
                                        j5 = ((long) fs2Var.readInt()) & 4294967295L;
                                    } else if (unsignedShort3 == 8) {
                                        unsignedShort = fs2Var.readShort();
                                    } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                        unsignedShort = fs2Var.readInt();
                                    } else {
                                        j5 = -1;
                                    }
                                    if (z2 != 0) {
                                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ds2Var.f6614b));
                                    }
                                    if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                        hashSet = hashSet2;
                                        if (z2 != 0) {
                                            strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                            if (i5 != -1) {
                                                strM7221i = strM7221i + " (total length: " + i5 + ")";
                                            }
                                            Log.d("ExifInterface", strM7221i);
                                        }
                                    } else {
                                        hashSet = hashSet2;
                                        if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                            fs2Var.m3647g(j5);
                                            m4286u(fs2Var, num.intValue());
                                        } else if (z2 != 0) {
                                            Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                        }
                                    }
                                    fs2Var.m3647g(j3);
                                } else {
                                    unsignedShort = fs2Var.readUnsignedShort();
                                }
                                j5 = unsignedShort;
                                if (z2 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ds2Var.f6614b));
                                }
                                if (j5 > 0) {
                                    hashSet = hashSet2;
                                    if (z2 != 0) {
                                        strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strM7221i = strM7221i + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strM7221i);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (z2 != 0) {
                                        strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strM7221i = strM7221i + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strM7221i);
                                    }
                                }
                                fs2Var.m3647g(j3);
                            } else {
                                hashSet = hashSet2;
                                j4 = j3;
                                int i7 = fs2Var.f3194j + this.f11744i;
                                byte[] bArr = new byte[(int) j2];
                                fs2Var.readFully(bArr);
                                cs2 cs2Var = new cs2(i7, bArr, unsignedShort3, i6);
                                HashMap map = mapArr[i];
                                str = ds2Var.f6614b;
                                map.put(str, cs2Var);
                                if ("DNGVersion".equals(str)) {
                                    this.f11738c = 3;
                                }
                                if (((!"Make".equals(str) || "Model".equals(str)) && cs2Var.m2096f(this.f11742g).contains("PENTAX")) || ("Compression".equals(str) && cs2Var.m2095e(this.f11742g) == 65535)) {
                                    this.f11738c = 8;
                                }
                                if (fs2Var.f3194j != j4) {
                                    fs2Var.m3647g(j4);
                                }
                            }
                        } else {
                            fs2Var.m3647g(j3);
                            hashSet = hashSet2;
                        }
                        s2 = (short) (s2 + 1);
                        hashSet2 = hashSet;
                        s = s3;
                        z2 = z2;
                    }
                    j = j6;
                    if (z2 != 0) {
                        Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                    }
                    j2 = 0;
                    z = false;
                    j3 = j;
                    if (z) {
                        fs2Var.m3647g(j3);
                        hashSet = hashSet2;
                    } else {
                        if (j2 > 4) {
                            i3 = fs2Var.readInt();
                            if (z2 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i3);
                            }
                            if (this.f11738c == 7) {
                                if ("MakerNote".equals(ds2Var.f6614b)) {
                                    this.f11745j = i3;
                                } else if (i != 6) {
                                }
                            }
                            fs2Var.m3647g(i3);
                        } else {
                            j3 = j3;
                            unsignedShort2 = unsignedShort2;
                            ds2Var = ds2Var;
                        }
                        num = (Integer) f11719M.get(Integer.valueOf(unsignedShort2));
                        if (z2 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) fs2Var.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    if (unsignedShort3 != 9) {
                                    }
                                    unsignedShort = fs2Var.readInt();
                                } else {
                                    unsignedShort = fs2Var.readShort();
                                }
                                if (z2 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ds2Var.f6614b));
                                }
                                if (j5 > 0) {
                                    hashSet = hashSet2;
                                    if (z2 != 0) {
                                        strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strM7221i = strM7221i + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strM7221i);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (z2 != 0) {
                                        strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strM7221i = strM7221i + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strM7221i);
                                    }
                                }
                                fs2Var.m3647g(j3);
                            } else {
                                unsignedShort = fs2Var.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z2 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ds2Var.f6614b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z2 != 0) {
                                    strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strM7221i = strM7221i + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM7221i);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z2 != 0) {
                                    strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strM7221i = strM7221i + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM7221i);
                                }
                            }
                            fs2Var.m3647g(j3);
                        } else {
                            hashSet = hashSet2;
                            j4 = j3;
                            int i8 = fs2Var.f3194j + this.f11744i;
                            byte[] bArr2 = new byte[(int) j2];
                            fs2Var.readFully(bArr2);
                            cs2 cs2Var2 = new cs2(i8, bArr2, unsignedShort3, i6);
                            HashMap map2 = mapArr[i];
                            str = ds2Var.f6614b;
                            map2.put(str, cs2Var2);
                            if ("DNGVersion".equals(str)) {
                                this.f11738c = 3;
                            }
                            if (!"Make".equals(str)) {
                            }
                            this.f11738c = 8;
                            if (fs2Var.f3194j != j4) {
                                fs2Var.m3647g(j4);
                            }
                        }
                    }
                    s2 = (short) (s2 + 1);
                    hashSet2 = hashSet;
                    s = s3;
                    z2 = z2;
                } else if (z2) {
                    Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
                }
                j = j6;
                j2 = 0;
                z = false;
                j3 = j;
                if (z) {
                    fs2Var.m3647g(j3);
                    hashSet = hashSet2;
                } else {
                    if (j2 > 4) {
                        i3 = fs2Var.readInt();
                        if (z2 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i3);
                        }
                        if (this.f11738c == 7) {
                            if ("MakerNote".equals(ds2Var.f6614b)) {
                                this.f11745j = i3;
                            } else if (i != 6) {
                            }
                        }
                        fs2Var.m3647g(i3);
                    } else {
                        j3 = j3;
                        unsignedShort2 = unsignedShort2;
                        ds2Var = ds2Var;
                    }
                    num = (Integer) f11719M.get(Integer.valueOf(unsignedShort2));
                    if (z2 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) fs2Var.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = fs2Var.readInt();
                            } else {
                                unsignedShort = fs2Var.readShort();
                            }
                            if (z2 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ds2Var.f6614b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z2 != 0) {
                                    strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strM7221i = strM7221i + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM7221i);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z2 != 0) {
                                    strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strM7221i = strM7221i + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM7221i);
                                }
                            }
                            fs2Var.m3647g(j3);
                        } else {
                            unsignedShort = fs2Var.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z2 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ds2Var.f6614b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z2 != 0) {
                                strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strM7221i = strM7221i + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strM7221i);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z2 != 0) {
                                strM7221i = ml1.m7221i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strM7221i = strM7221i + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strM7221i);
                            }
                        }
                        fs2Var.m3647g(j3);
                    } else {
                        hashSet = hashSet2;
                        j4 = j3;
                        int i9 = fs2Var.f3194j + this.f11744i;
                        byte[] bArr3 = new byte[(int) j2];
                        fs2Var.readFully(bArr3);
                        cs2 cs2Var3 = new cs2(i9, bArr3, unsignedShort3, i6);
                        HashMap map3 = mapArr[i];
                        str = ds2Var.f6614b;
                        map3.put(str, cs2Var3);
                        if ("DNGVersion".equals(str)) {
                            this.f11738c = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.f11738c = 8;
                        if (fs2Var.f3194j != j4) {
                            fs2Var.m3647g(j4);
                        }
                    }
                }
                s2 = (short) (s2 + 1);
                hashSet2 = hashSet;
                s = s3;
                z2 = z2;
            }
            HashSet hashSet3 = hashSet2;
            boolean z3 = z2;
            int i10 = fs2Var.readInt();
            if (z3) {
                Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i10)));
            }
            long j7 = i10;
            if (j7 <= 0) {
                if (z3) {
                    Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i10);
                    return;
                }
                return;
            }
            if (hashSet3.contains(Integer.valueOf(i10))) {
                if (z3) {
                    Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i10);
                    return;
                }
                return;
            }
            fs2Var.m3647g(j7);
            if (mapArr[4].isEmpty()) {
                m4286u(fs2Var, 4);
            } else if (mapArr[5].isEmpty()) {
                m4286u(fs2Var, 5);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m4287v(int i, String str, String str2) {
        HashMap[] mapArr = this.f11740e;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (cs2) map.get(str));
        mapArr[i].remove(str);
    }

    /* JADX INFO: renamed from: w */
    public final void m4288w(bs2 bs2Var) throws IOException {
        cs2 cs2Var;
        int iM2095e;
        HashMap map = this.f11740e[4];
        cs2 cs2Var2 = (cs2) map.get("Compression");
        if (cs2Var2 == null) {
            m4281o(bs2Var, map);
            return;
        }
        int iM2095e2 = cs2Var2.m2095e(this.f11742g);
        if (iM2095e2 != 1) {
            if (iM2095e2 == 6) {
                m4281o(bs2Var, map);
                return;
            } else if (iM2095e2 != 7) {
                return;
            }
        }
        cs2 cs2Var3 = (cs2) map.get("BitsPerSample");
        if (cs2Var3 != null) {
            int[] iArr = (int[]) cs2Var3.m2097g(this.f11742g);
            int[] iArr2 = f11724o;
            if (Arrays.equals(iArr2, iArr) || (this.f11738c == 3 && (cs2Var = (cs2) map.get("PhotometricInterpretation")) != null && (((iM2095e = cs2Var.m2095e(this.f11742g)) == 1 && Arrays.equals(iArr, f11725p)) || (iM2095e == 6 && Arrays.equals(iArr, iArr2))))) {
                cs2 cs2Var4 = (cs2) map.get("StripOffsets");
                cs2 cs2Var5 = (cs2) map.get("StripByteCounts");
                if (cs2Var4 == null || cs2Var5 == null) {
                    return;
                }
                long[] jArrM9103o = r00.m9103o(cs2Var4.m2097g(this.f11742g));
                long[] jArrM9103o2 = r00.m9103o(cs2Var5.m2097g(this.f11742g));
                if (jArrM9103o == null || jArrM9103o.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrM9103o2 == null || jArrM9103o2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrM9103o.length != jArrM9103o2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrM9103o2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.f11743h = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < jArrM9103o.length; i3++) {
                    int i4 = (int) jArrM9103o[i3];
                    int i5 = (int) jArrM9103o2[i3];
                    if (i3 < jArrM9103o.length - 1 && i4 + i5 != jArrM9103o[i3 + 1]) {
                        this.f11743h = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        bs2Var.m1315f(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            bs2Var.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.f11743h) {
                    long j3 = jArrM9103o[0];
                    return;
                }
                return;
            }
        }
        if (f11723n) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m4289x(int i, int i2) {
        HashMap[] mapArr = this.f11740e;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z = f11723n;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        cs2 cs2Var = (cs2) mapArr[i].get("ImageLength");
        cs2 cs2Var2 = (cs2) mapArr[i].get("ImageWidth");
        cs2 cs2Var3 = (cs2) mapArr[i2].get("ImageLength");
        cs2 cs2Var4 = (cs2) mapArr[i2].get("ImageWidth");
        if (cs2Var == null || cs2Var2 == null) {
            if (z) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cs2Var3 == null || cs2Var4 == null) {
            if (z) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM2095e = cs2Var.m2095e(this.f11742g);
        int iM2095e2 = cs2Var2.m2095e(this.f11742g);
        int iM2095e3 = cs2Var3.m2095e(this.f11742g);
        int iM2095e4 = cs2Var4.m2095e(this.f11742g);
        if (iM2095e >= iM2095e3 || iM2095e2 >= iM2095e4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    /* JADX INFO: renamed from: y */
    public final void m4290y(fs2 fs2Var, int i) throws IOException {
        cs2 cs2VarM2093c;
        cs2 cs2VarM2093c2;
        HashMap[] mapArr = this.f11740e;
        cs2 cs2Var = (cs2) mapArr[i].get("DefaultCropSize");
        cs2 cs2Var2 = (cs2) mapArr[i].get("SensorTopBorder");
        cs2 cs2Var3 = (cs2) mapArr[i].get("SensorLeftBorder");
        cs2 cs2Var4 = (cs2) mapArr[i].get("SensorBottomBorder");
        cs2 cs2Var5 = (cs2) mapArr[i].get("SensorRightBorder");
        if (cs2Var != null) {
            int i2 = cs2Var.f5031a;
            ByteOrder byteOrder = this.f11742g;
            if (i2 == 5) {
                es2[] es2VarArr = (es2[]) cs2Var.m2097g(byteOrder);
                if (es2VarArr == null || es2VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(es2VarArr));
                    return;
                }
                cs2VarM2093c = cs2.m2092b(es2VarArr[0], this.f11742g);
                cs2VarM2093c2 = cs2.m2092b(es2VarArr[1], this.f11742g);
            } else {
                int[] iArr = (int[]) cs2Var.m2097g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                cs2VarM2093c = cs2.m2093c(iArr[0], this.f11742g);
                cs2VarM2093c2 = cs2.m2093c(iArr[1], this.f11742g);
            }
            mapArr[i].put("ImageWidth", cs2VarM2093c);
            mapArr[i].put("ImageLength", cs2VarM2093c2);
            return;
        }
        if (cs2Var2 != null && cs2Var3 != null && cs2Var4 != null && cs2Var5 != null) {
            int iM2095e = cs2Var2.m2095e(this.f11742g);
            int iM2095e2 = cs2Var4.m2095e(this.f11742g);
            int iM2095e3 = cs2Var5.m2095e(this.f11742g);
            int iM2095e4 = cs2Var3.m2095e(this.f11742g);
            if (iM2095e2 <= iM2095e || iM2095e3 <= iM2095e4) {
                return;
            }
            cs2 cs2VarM2093c3 = cs2.m2093c(iM2095e2 - iM2095e, this.f11742g);
            cs2 cs2VarM2093c4 = cs2.m2093c(iM2095e3 - iM2095e4, this.f11742g);
            mapArr[i].put("ImageLength", cs2VarM2093c3);
            mapArr[i].put("ImageWidth", cs2VarM2093c4);
            return;
        }
        cs2 cs2Var6 = (cs2) mapArr[i].get("ImageLength");
        cs2 cs2Var7 = (cs2) mapArr[i].get("ImageWidth");
        if (cs2Var6 == null || cs2Var7 == null) {
            cs2 cs2Var8 = (cs2) mapArr[i].get("JPEGInterchangeFormat");
            cs2 cs2Var9 = (cs2) mapArr[i].get("JPEGInterchangeFormatLength");
            if (cs2Var8 == null || cs2Var9 == null) {
                return;
            }
            int iM2095e5 = cs2Var8.m2095e(this.f11742g);
            int iM2095e6 = cs2Var8.m2095e(this.f11742g);
            fs2Var.m3647g(iM2095e5);
            byte[] bArr = new byte[iM2095e6];
            fs2Var.readFully(bArr);
            m4271e(new bs2(bArr), iM2095e5, i);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m4291z() {
        m4289x(0, 5);
        m4289x(0, 4);
        m4289x(5, 4);
        HashMap[] mapArr = this.f11740e;
        cs2 cs2Var = (cs2) mapArr[1].get("PixelXDimension");
        cs2 cs2Var2 = (cs2) mapArr[1].get("PixelYDimension");
        if (cs2Var != null && cs2Var2 != null) {
            mapArr[0].put("ImageWidth", cs2Var);
            mapArr[0].put("ImageLength", cs2Var2);
        }
        if (mapArr[4].isEmpty() && m4282p(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!m4282p(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m4287v(0, "ThumbnailOrientation", "Orientation");
        m4287v(0, "ThumbnailImageLength", "ImageLength");
        m4287v(0, "ThumbnailImageWidth", "ImageWidth");
        m4287v(5, "ThumbnailOrientation", "Orientation");
        m4287v(5, "ThumbnailImageLength", "ImageLength");
        m4287v(5, "ThumbnailImageWidth", "ImageWidth");
        m4287v(4, "Orientation", "ThumbnailOrientation");
        m4287v(4, "ImageLength", "ThumbnailImageLength");
        m4287v(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
