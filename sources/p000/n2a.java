package p000;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n2a {

    /* JADX INFO: renamed from: a */
    public static final Comparator f23160a;

    static {
        Comparator comparator;
        try {
            Object[] enumConstants = Class.forName(n2a.class.getName().concat("$UnsafeComparator")).getEnumConstants();
            Objects.requireNonNull(enumConstants);
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = m2a.f20758i;
        }
        f23160a = comparator;
    }
}
