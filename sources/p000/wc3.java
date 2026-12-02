package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import java.net.URLConnection;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wc3 {

    /* JADX INFO: renamed from: b */
    public static wc3 f38509b;

    /* JADX INFO: renamed from: a */
    public final Context f38510a;

    public wc3(Context context, byte b) {
        switch (b) {
            case 1:
                this.f38510a = context;
                break;
            default:
                this.f38510a = context.getApplicationContext();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static wc3 m11458a(Context context) {
        wc3 wc3Var;
        tt4.m10387m(context);
        synchronized (wc3.class) {
            wc3Var = f38509b;
            if (wc3Var == null) {
                w1a w1aVar = p3a.f26763a;
                synchronized (p3a.class) {
                    try {
                        if (p3a.f26765c == null) {
                            p3a.f26765c = context.getApplicationContext();
                        } else {
                            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                wc3Var = new wc3(context, (byte) 0);
                f38509b = wc3Var;
            }
        }
        return wc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x026d  */
    /* JADX INFO: renamed from: b */
    public static String m11459b(String str) {
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        if (strGuessContentTypeFromName == null) {
            byte b = 46;
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                String lowerCase = str.substring(iLastIndexOf + 1).toLowerCase();
                lowerCase.getClass();
                switch (lowerCase.hashCode()) {
                    case 3315:
                        b = !lowerCase.equals("gz") ? (byte) -1 : (byte) 0;
                        break;
                    case 3401:
                        b = !lowerCase.equals("js") ? (byte) -1 : (byte) 1;
                        break;
                    case 97669:
                        b = !lowerCase.equals("bmp") ? (byte) -1 : (byte) 2;
                        break;
                    case 98819:
                        b = !lowerCase.equals("css") ? (byte) -1 : (byte) 3;
                        break;
                    case 102340:
                        b = !lowerCase.equals("gif") ? (byte) -1 : (byte) 4;
                        break;
                    case 103649:
                        b = !lowerCase.equals("htm") ? (byte) -1 : (byte) 5;
                        break;
                    case 104085:
                        b = !lowerCase.equals("ico") ? (byte) -1 : (byte) 6;
                        break;
                    case 105441:
                        b = !lowerCase.equals("jpg") ? (byte) -1 : (byte) 7;
                        break;
                    case 106458:
                        b = !lowerCase.equals("m4a") ? (byte) -1 : (byte) 8;
                        break;
                    case 106479:
                        b = !lowerCase.equals("m4v") ? (byte) -1 : (byte) 9;
                        break;
                    case 108089:
                        b = !lowerCase.equals("mht") ? (byte) -1 : (byte) 10;
                        break;
                    case 108150:
                        b = !lowerCase.equals("mjs") ? (byte) -1 : (byte) 11;
                        break;
                    case 108272:
                        b = !lowerCase.equals("mp3") ? (byte) -1 : (byte) 12;
                        break;
                    case 108273:
                        b = !lowerCase.equals("mp4") ? (byte) -1 : (byte) 13;
                        break;
                    case 108324:
                        b = !lowerCase.equals("mpg") ? (byte) -1 : (byte) 14;
                        break;
                    case 109961:
                        b = !lowerCase.equals("oga") ? (byte) -1 : (byte) 15;
                        break;
                    case 109967:
                        b = !lowerCase.equals("ogg") ? (byte) -1 : (byte) 16;
                        break;
                    case 109973:
                        b = !lowerCase.equals("ogm") ? (byte) -1 : (byte) 17;
                        break;
                    case 109982:
                        b = !lowerCase.equals("ogv") ? (byte) -1 : (byte) 18;
                        break;
                    case 110834:
                        b = !lowerCase.equals("pdf") ? (byte) -1 : (byte) 19;
                        break;
                    case 111030:
                        b = !lowerCase.equals("pjp") ? (byte) -1 : (byte) 20;
                        break;
                    case 111145:
                        b = !lowerCase.equals("png") ? (byte) -1 : (byte) 21;
                        break;
                    case 114276:
                        b = !lowerCase.equals("svg") ? (byte) -1 : (byte) 22;
                        break;
                    case 114791:
                        b = !lowerCase.equals("tgz") ? (byte) -1 : (byte) 23;
                        break;
                    case 114833:
                        b = !lowerCase.equals("tif") ? (byte) -1 : (byte) 24;
                        break;
                    case 117484:
                        b = !lowerCase.equals("wav") ? (byte) -1 : (byte) 25;
                        break;
                    case 118660:
                        b = !lowerCase.equals("xht") ? (byte) -1 : (byte) 26;
                        break;
                    case 118807:
                        b = !lowerCase.equals("xml") ? (byte) -1 : (byte) 27;
                        break;
                    case 120609:
                        b = !lowerCase.equals("zip") ? (byte) -1 : (byte) 28;
                        break;
                    case 3000872:
                        b = !lowerCase.equals("apng") ? (byte) -1 : (byte) 29;
                        break;
                    case 3145576:
                        b = !lowerCase.equals("flac") ? (byte) -1 : (byte) 30;
                        break;
                    case 3213227:
                        b = !lowerCase.equals("html") ? (byte) -1 : (byte) 31;
                        break;
                    case 3259225:
                        b = !lowerCase.equals("jfif") ? (byte) -1 : (byte) 32;
                        break;
                    case 3268712:
                        b = !lowerCase.equals("jpeg") ? (byte) -1 : (byte) 33;
                        break;
                    case 3271912:
                        b = !lowerCase.equals("json") ? (byte) -1 : (byte) 34;
                        break;
                    case 3358085:
                        b = !lowerCase.equals("mpeg") ? (byte) -1 : (byte) 35;
                        break;
                    case 3418175:
                        b = !lowerCase.equals("opus") ? (byte) -1 : (byte) 36;
                        break;
                    case 3529614:
                        b = !lowerCase.equals("shtm") ? (byte) -1 : (byte) 37;
                        break;
                    case 3542678:
                        b = !lowerCase.equals("svgz") ? (byte) -1 : (byte) 38;
                        break;
                    case 3559925:
                        b = !lowerCase.equals("tiff") ? (byte) -1 : (byte) 39;
                        break;
                    case 3642020:
                        b = !lowerCase.equals("wasm") ? (byte) -1 : (byte) 40;
                        break;
                    case 3645337:
                        b = !lowerCase.equals("webm") ? (byte) -1 : (byte) 41;
                        break;
                    case 3645340:
                        b = !lowerCase.equals("webp") ? (byte) -1 : (byte) 42;
                        break;
                    case 3655064:
                        b = !lowerCase.equals("woff") ? (byte) -1 : (byte) 43;
                        break;
                    case 3678569:
                        b = !lowerCase.equals("xhtm") ? (byte) -1 : (byte) 44;
                        break;
                    case 96488848:
                        b = !lowerCase.equals("ehtml") ? (byte) -1 : (byte) 45;
                        break;
                    case 103877016:
                        if (!lowerCase.equals("mhtml")) {
                            b = -1;
                        }
                        break;
                    case 106703064:
                        b = !lowerCase.equals("pjpeg") ? (byte) -1 : (byte) 47;
                        break;
                    case 109418142:
                        b = !lowerCase.equals("shtml") ? (byte) -1 : (byte) 48;
                        break;
                    case 114035747:
                        b = !lowerCase.equals("xhtml") ? (byte) -1 : (byte) 49;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                    case 23:
                        strGuessContentTypeFromName = "application/gzip";
                        break;
                    case 1:
                    case 11:
                        strGuessContentTypeFromName = "text/javascript";
                        break;
                    case 2:
                        strGuessContentTypeFromName = "image/bmp";
                        break;
                    case 3:
                        strGuessContentTypeFromName = "text/css";
                        break;
                    case 4:
                        strGuessContentTypeFromName = "image/gif";
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                    case 31:
                    case 37:
                    case 45:
                    case 48:
                        strGuessContentTypeFromName = "text/html";
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        strGuessContentTypeFromName = "image/x-icon";
                        break;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    case 20:
                    case 32:
                    case 33:
                    case 47:
                        strGuessContentTypeFromName = "image/jpeg";
                        break;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        strGuessContentTypeFromName = "audio/x-m4a";
                        break;
                    case 9:
                    case 13:
                        strGuessContentTypeFromName = "video/mp4";
                        break;
                    case 10:
                    case 46:
                        strGuessContentTypeFromName = "multipart/related";
                        break;
                    case 12:
                        strGuessContentTypeFromName = "audio/mpeg";
                        break;
                    case 14:
                    case 35:
                        strGuessContentTypeFromName = "video/mpeg";
                        break;
                    case 15:
                    case 16:
                    case 36:
                        strGuessContentTypeFromName = "audio/ogg";
                        break;
                    case 17:
                    case 18:
                        strGuessContentTypeFromName = "video/ogg";
                        break;
                    case 19:
                        strGuessContentTypeFromName = "application/pdf";
                        break;
                    case 21:
                        strGuessContentTypeFromName = "image/png";
                        break;
                    case 22:
                    case 38:
                        strGuessContentTypeFromName = "image/svg+xml";
                        break;
                    case 24:
                    case 39:
                        strGuessContentTypeFromName = "image/tiff";
                        break;
                    case 25:
                        strGuessContentTypeFromName = "audio/wav";
                        break;
                    case 26:
                    case 44:
                    case 49:
                        strGuessContentTypeFromName = "application/xhtml+xml";
                        break;
                    case 27:
                        strGuessContentTypeFromName = "text/xml";
                        break;
                    case 28:
                        strGuessContentTypeFromName = "application/zip";
                        break;
                    case 29:
                        strGuessContentTypeFromName = "image/apng";
                        break;
                    case 30:
                        strGuessContentTypeFromName = "audio/flac";
                        break;
                    case 34:
                        strGuessContentTypeFromName = "application/json";
                        break;
                    case 40:
                        strGuessContentTypeFromName = "application/wasm";
                        break;
                    case 41:
                        strGuessContentTypeFromName = "video/webm";
                        break;
                    case 42:
                        strGuessContentTypeFromName = "image/webp";
                        break;
                    case 43:
                        strGuessContentTypeFromName = "application/font-woff";
                        break;
                    default:
                        strGuessContentTypeFromName = null;
                        break;
                }
            } else {
                strGuessContentTypeFromName = null;
            }
        }
        return strGuessContentTypeFromName == null ? "text/plain" : strGuessContentTypeFromName;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m11460c(PackageInfo packageInfo, boolean z) {
        q0a q0aVar;
        int iHighestOneBit;
        if (packageInfo != null) {
            if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                q0a q0aVar2 = z ? n3a.f23199c : n3a.f23198b;
                int i = Build.VERSION.SDK_INT;
                if (i < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] byteArray = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        byteArray = signatureArr[0].toByteArray();
                    }
                    if (byteArray != null) {
                        j0a j0aVar = o0a.f24651l;
                        Object[] objArr = {byteArray};
                        rq4.m9382B(1, objArr);
                        q0aVar = new q0a(1, objArr);
                    } else {
                        j0a j0aVar2 = o0a.f24651l;
                        q0aVar = q0a.f28203o;
                    }
                } else {
                    if (i < 28) {
                        throw new IllegalStateException();
                    }
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                        j0a j0aVar3 = o0a.f24651l;
                        q0aVar = q0a.f28203o;
                    } else {
                        j0a j0aVar4 = o0a.f24651l;
                        Object[] objArrCopyOf = new Object[4];
                        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                        int length = signingCertificateHistory.length;
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < length) {
                            byte[] byteArray2 = signingCertificateHistory[i2].toByteArray();
                            byteArray2.getClass();
                            int length2 = objArrCopyOf.length;
                            int i4 = i3 + 1;
                            if (i4 < 0) {
                                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                            }
                            if (i4 <= length2) {
                                iHighestOneBit = length2;
                            } else {
                                iHighestOneBit = (length2 >> 1) + length2 + 1;
                                if (iHighestOneBit < i4) {
                                    iHighestOneBit = Integer.highestOneBit(i3) << 1;
                                }
                                if (iHighestOneBit < 0) {
                                    iHighestOneBit = Integer.MAX_VALUE;
                                }
                            }
                            if (iHighestOneBit > length2) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iHighestOneBit);
                            }
                            objArrCopyOf[i3] = byteArray2;
                            i2++;
                            i3 = i4;
                        }
                        q0aVar = i3 == 0 ? q0a.f28203o : new q0a(i3, objArrCopyOf);
                    }
                }
                if (q0aVar.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                o0a o0aVarMo6442k = q0aVar.mo6442k();
                int size = o0aVarMo6442k.size();
                int i5 = 0;
                while (i5 < size) {
                    byte[] bArr = (byte[]) o0aVarMo6442k.get(i5);
                    j0a j0aVarListIterator = q0aVar2.listIterator(0);
                    do {
                        int i6 = i5 + 1;
                        if (!j0aVarListIterator.hasNext()) {
                            i5 = i6;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) j0aVarListIterator.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z ? m11461d(packageInfo, n3a.f23197a) : m11461d(packageInfo, n3a.f23197a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static i3a m11461d(PackageInfo packageInfo, i3a... i3aVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            l3a l3aVar = new l3a(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < i3aVarArr.length; i++) {
                if (i3aVarArr[i].equals(l3aVar)) {
                    return i3aVarArr[i];
                }
            }
        }
        return null;
    }
}
