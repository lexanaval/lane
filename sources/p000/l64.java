package p000;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l64 implements yo5, zh9 {

    /* JADX INFO: renamed from: a */
    public final boolean f19207a = true;

    /* JADX INFO: renamed from: b */
    public final JsonWriter f19208b;

    /* JADX INFO: renamed from: c */
    public final HashMap f19209c;

    /* JADX INFO: renamed from: d */
    public final HashMap f19210d;

    /* JADX INFO: renamed from: e */
    public final o44 f19211e;

    /* JADX INFO: renamed from: f */
    public final boolean f19212f;

    public l64(BufferedWriter bufferedWriter, HashMap map, HashMap map2, o44 o44Var, boolean z) {
        this.f19208b = new JsonWriter(bufferedWriter);
        this.f19209c = map;
        this.f19210d = map2;
        this.f19211e = o44Var;
        this.f19212f = z;
    }

    @Override // p000.yo5
    /* JADX INFO: renamed from: a */
    public final yo5 mo6574a(pt2 pt2Var, Object obj) throws IOException {
        m6578g(obj, pt2Var.f27848a);
        return this;
    }

    @Override // p000.zh9
    /* JADX INFO: renamed from: b */
    public final zh9 mo215b(String str) throws IOException {
        m6579h();
        this.f19208b.value(str);
        return this;
    }

    @Override // p000.zh9
    /* JADX INFO: renamed from: c */
    public final zh9 mo216c(boolean z) throws IOException {
        m6579h();
        this.f19208b.value(z);
        return this;
    }

    @Override // p000.yo5
    /* JADX INFO: renamed from: d */
    public final yo5 mo6575d(pt2 pt2Var, int i) throws IOException {
        String str = pt2Var.f27848a;
        m6579h();
        JsonWriter jsonWriter = this.f19208b;
        jsonWriter.name(str);
        m6579h();
        jsonWriter.value(i);
        return this;
    }

    @Override // p000.yo5
    /* JADX INFO: renamed from: e */
    public final yo5 mo6576e(pt2 pt2Var, long j) throws IOException {
        String str = pt2Var.f27848a;
        m6579h();
        JsonWriter jsonWriter = this.f19208b;
        jsonWriter.name(str);
        m6579h();
        jsonWriter.value(j);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final l64 m6577f(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f19208b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m6577f(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m6578g(entry.getValue(), (String) key);
                    } catch (ClassCastException e) {
                        throw new io2(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            xo5 xo5Var = (xo5) this.f19209c.get(obj.getClass());
            if (xo5Var != null) {
                jsonWriter.beginObject();
                xo5Var.mo2883a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            yh9 yh9Var = (yh9) this.f19210d.get(obj.getClass());
            if (yh9Var != null) {
                yh9Var.mo2883a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f19211e.mo2883a(obj, this);
                throw null;
            }
            String strName = ((Enum) obj).name();
            m6579h();
            jsonWriter.value(strName);
            return this;
        }
        if (obj instanceof byte[]) {
            m6579h();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                jsonWriter.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                long j = jArr[i];
                m6579h();
                jsonWriter.value(j);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                jsonWriter.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                jsonWriter.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i < length5) {
                m6577f(numberArr[i]);
                i++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i < length6) {
                m6577f(objArr[i]);
                i++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final l64 m6578g(Object obj, String str) throws IOException {
        boolean z = this.f19212f;
        JsonWriter jsonWriter = this.f19208b;
        if (z) {
            if (obj == null) {
                return this;
            }
            m6579h();
            jsonWriter.name(str);
            m6577f(obj);
            return this;
        }
        m6579h();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        m6577f(obj);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m6579h() {
        if (this.f19207a) {
            return;
        }
        fr2.m3619r("Parent context used since this context was created. Cannot use this context anymore.");
    }
}
