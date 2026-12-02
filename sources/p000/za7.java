package p000;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class za7 implements yo5 {

    /* JADX INFO: renamed from: e */
    public static final Charset f43093e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: f */
    public static final pt2 f43094f = new pt2("key", ov6.m8191s(ov6.m8189q(wa7.class, new t80(1))));

    /* JADX INFO: renamed from: g */
    public static final pt2 f43095g = new pt2("value", ov6.m8191s(ov6.m8189q(wa7.class, new t80(2))));

    /* JADX INFO: renamed from: h */
    public static final o44 f43096h = new o44((byte) 1);

    /* JADX INFO: renamed from: a */
    public OutputStream f43097a;

    /* JADX INFO: renamed from: b */
    public final HashMap f43098b;

    /* JADX INFO: renamed from: c */
    public final HashMap f43099c;

    /* JADX INFO: renamed from: d */
    public final ab7 f43100d = new ab7(this);

    public za7(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2) {
        this.f43097a = byteArrayOutputStream;
        this.f43098b = map;
        this.f43099c = map2;
    }

    /* JADX INFO: renamed from: h */
    public static int m12909h(pt2 pt2Var) {
        wa7 wa7Var = (wa7) ((Annotation) pt2Var.f27849b.get(wa7.class));
        if (wa7Var != null) {
            return wa7Var.tag();
        }
        throw new io2("Field has no @Protobuf config");
    }

    @Override // p000.yo5
    /* JADX INFO: renamed from: a */
    public final yo5 mo6574a(pt2 pt2Var, Object obj) {
        m12912f(pt2Var, obj, true);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m12910b(pt2 pt2Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        wa7 wa7Var = (wa7) ((Annotation) pt2Var.f27849b.get(wa7.class));
        if (wa7Var == null) {
            throw new io2("Field has no @Protobuf config");
        }
        int iOrdinal = wa7Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            m12914i(wa7Var.tag() << 3);
            m12914i(i);
        } else if (iOrdinal == 1) {
            m12914i(wa7Var.tag() << 3);
            m12914i((i << 1) ^ (i >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m12914i((wa7Var.tag() << 3) | 5);
            this.f43097a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12911c(pt2 pt2Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        wa7 wa7Var = (wa7) ((Annotation) pt2Var.f27849b.get(wa7.class));
        if (wa7Var == null) {
            throw new io2("Field has no @Protobuf config");
        }
        int iOrdinal = wa7Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            m12914i(wa7Var.tag() << 3);
            m12915j(j);
        } else if (iOrdinal == 1) {
            m12914i(wa7Var.tag() << 3);
            m12915j((j << 1) ^ (j >> 63));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m12914i((wa7Var.tag() << 3) | 1);
            this.f43097a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    @Override // p000.yo5
    /* JADX INFO: renamed from: d */
    public final yo5 mo6575d(pt2 pt2Var, int i) {
        m12910b(pt2Var, i, true);
        return this;
    }

    @Override // p000.yo5
    /* JADX INFO: renamed from: e */
    public final yo5 mo6576e(pt2 pt2Var, long j) throws IOException {
        m12911c(pt2Var, j, true);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final void m12912f(pt2 pt2Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                m12914i((m12909h(pt2Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(f43093e);
                m12914i(bytes.length);
                this.f43097a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m12912f(pt2Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m12913g(f43096h, pt2Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                double dDoubleValue = ((Double) obj).doubleValue();
                if (z && dDoubleValue == 0.0d) {
                    return;
                }
                m12914i((m12909h(pt2Var) << 3) | 1);
                this.f43097a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
                return;
            }
            if (obj instanceof Float) {
                float fFloatValue = ((Float) obj).floatValue();
                if (z && fFloatValue == 0.0f) {
                    return;
                }
                m12914i((m12909h(pt2Var) << 3) | 5);
                this.f43097a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
                return;
            }
            if (obj instanceof Number) {
                m12911c(pt2Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                m12910b(pt2Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                m12914i((m12909h(pt2Var) << 3) | 2);
                m12914i(bArr.length);
                this.f43097a.write(bArr);
                return;
            }
            xo5 xo5Var = (xo5) this.f43098b.get(obj.getClass());
            if (xo5Var != null) {
                m12913g(xo5Var, pt2Var, obj, z);
                return;
            }
            yh9 yh9Var = (yh9) this.f43099c.get(obj.getClass());
            if (yh9Var != null) {
                ab7 ab7Var = this.f43100d;
                ab7Var.f469a = false;
                ab7Var.f471c = pt2Var;
                ab7Var.f470b = z;
                yh9Var.mo2883a(obj, ab7Var);
                return;
            }
            if (obj instanceof ua7) {
                m12910b(pt2Var, ((ua7) obj).mo211a(), true);
            } else if (obj instanceof Enum) {
                m12910b(pt2Var, ((Enum) obj).ordinal(), true);
            } else {
                m12913g(yb4.f41635k, pt2Var, obj, z);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12913g(xo5 xo5Var, pt2 pt2Var, Object obj, boolean z) throws IOException {
        vj4 vj4Var = new vj4();
        vj4Var.f37179i = 0L;
        try {
            OutputStream outputStream = this.f43097a;
            this.f43097a = vj4Var;
            try {
                xo5Var.mo2883a(obj, this);
                this.f43097a = outputStream;
                long j = vj4Var.f37179i;
                vj4Var.close();
                if (z && j == 0) {
                    return;
                }
                m12914i((m12909h(pt2Var) << 3) | 2);
                m12915j(j);
                xo5Var.mo2883a(obj, this);
            } catch (Throwable th) {
                this.f43097a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                vj4Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12914i(int i) throws IOException {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.f43097a;
            if (j == 0) {
                outputStream.write(i & 127);
                return;
            } else {
                outputStream.write((i & 127) | 128);
                i >>>= 7;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12915j(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.f43097a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
