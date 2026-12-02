package p000;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c3a implements Comparable {
    /* JADX INFO: renamed from: d */
    public static int m1549d(byte b) {
        return (b >> 5) & 7;
    }

    /* JADX INFO: renamed from: e */
    public static c3a m1550e(byte... bArr) {
        bArr.getClass();
        e3a e3aVar = new e3a(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return yy4.m12772z(e3aVar);
        } finally {
            try {
                e3aVar.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int mo100a() {
        return m1549d((byte) -128);
    }

    /* JADX INFO: renamed from: b */
    public int mo1551b() {
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final c3a m1552c(Class cls) throws b3a {
        if (cls.isInstance(this)) {
            return (c3a) cls.cast(this);
        }
        throw new b3a(wv8.m11687f("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }
}
