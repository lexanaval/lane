package p000;

import java.io.File;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: renamed from: jb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0346jb implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15975i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f15976j;

    public /* synthetic */ C0346jb(w73 w73Var, byte b) {
        this.f15975i = b;
        this.f15976j = w73Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f15975i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f15976j;
        switch (b) {
            case 0:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 1:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 2:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 3:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 4:
                w73Var.mo240b();
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                w73Var.mo240b();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                w73Var.mo240b();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                w73Var.mo240b();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String str = hz5.f13543j;
                return C0431ll.m6871q((String) w73Var.mo240b());
            case 9:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 10:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 11:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 12:
                long jLongValue = ((Number) w73Var.mo240b()).longValue();
                if (jLongValue < 0) {
                    jLongValue = 0;
                }
                return Long.valueOf(jLongValue / 1000);
            case 13:
                try {
                    return (List) w73Var.mo240b();
                } catch (SSLPeerUnverifiedException unused) {
                    return wn2.f38991i;
                }
            case 14:
                w73Var.mo240b();
                return Boolean.TRUE;
            case 15:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 16:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 17:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 18:
                w73Var.mo240b();
                return dc9Var;
            case 19:
                return Boolean.valueOf(((Number) w73Var.mo240b()).floatValue() > 0.0f);
            case 20:
                w73Var.mo240b();
                return Boolean.TRUE;
            case 21:
                w73Var.mo240b();
                return Boolean.TRUE;
            case 22:
                w73Var.mo240b();
                return Boolean.TRUE;
            case 23:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 24:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 25:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 26:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 27:
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 28:
                w73Var.mo240b();
                return dc9Var;
            default:
                File file = (File) w73Var.mo240b();
                file.getClass();
                String name = file.getName();
                name.getClass();
                if (!nl8.m7633F0('.', name, "").equals("preferences_pb")) {
                    fr2.m3612k(file, " does not match required extension for Preferences file: preferences_pb", "File extension for file: ");
                    return null;
                }
                File absoluteFile = file.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
        }
    }
}
