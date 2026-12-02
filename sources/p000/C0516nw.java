package p000;

import android.os.Build;

/* JADX INFO: renamed from: nw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0516nw extends AbstractC0553ow {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ byte f24464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0516nw(String str) {
        super("IMPLEMENTATION_ONLY_FEATURE", str);
        this.f24464d = (byte) 3;
    }

    @Override // p000.AbstractC0553ow
    /* JADX INFO: renamed from: a */
    public final boolean mo7768a() {
        switch (this.f24464d) {
            case 0:
            case 1:
            case 4:
                return true;
            case 2:
            case 3:
                return false;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return Build.VERSION.SDK_INT >= 27;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return Build.VERSION.SDK_INT >= 28;
            default:
                return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0516nw(String str, String str2, byte b) {
        super(str, str2);
        this.f24464d = b;
    }
}
