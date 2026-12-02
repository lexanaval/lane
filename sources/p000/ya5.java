package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ya5 extends m48 {

    /* JADX INFO: renamed from: i */
    public final List f41610i;

    /* JADX INFO: renamed from: j */
    public final String f41611j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ya5(String str, String str2) {
        this(tc5.m10170m("Field '", str, "' is required for type with serial name '", str2, "', but it was missing"), null, zl5.m13004D(str), str2);
        str2.getClass();
    }

    public ya5(String str, ya5 ya5Var, List list, String str2) {
        super(str, ya5Var);
        this.f41610i = list;
        this.f41611j = str2;
    }
}
