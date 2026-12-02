package p000;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ko7 extends ku2 {

    /* JADX INFO: renamed from: n */
    public static final hz5 f18382n;

    /* JADX INFO: renamed from: k */
    public final ClassLoader f18383k;

    /* JADX INFO: renamed from: l */
    public final ku2 f18384l;

    /* JADX INFO: renamed from: m */
    public final rp8 f18385m;

    static {
        String str = hz5.f13543j;
        f18382n = C0431ll.m6871q("/");
    }

    public ko7(ClassLoader classLoader) {
        o64 o64Var = ku2.f18597i;
        o64Var.getClass();
        this.f18383k = classLoader;
        this.f18384l = o64Var;
        this.f18385m = new rp8(new zj5(this, (byte) 25));
    }

    /* JADX INFO: renamed from: O */
    public static String m6364O(hz5 hz5Var) {
        hz5 hz5Var2 = f18382n;
        hz5Var2.getClass();
        hz5Var.getClass();
        return AbstractC0151e.m2712a(hz5Var2, hz5Var, true).m4803d(hz5Var2).f13544i.m6017r();
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: B */
    public final au2 mo3974B(hz5 hz5Var) {
        hz5Var.getClass();
        if (!qu4.m8962r(hz5Var)) {
            return null;
        }
        String strM6364O = m6364O(hz5Var);
        for (ox5 ox5Var : (List) this.f18385m.getValue()) {
            au2 au2VarMo3974B = ((ku2) ox5Var.f26456i).mo3974B(((hz5) ox5Var.f26457j).m4804e(strM6364O));
            if (au2VarMo3974B != null) {
                return au2VarMo3974B;
            }
        }
        return null;
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: H */
    public final n64 mo3975H(hz5 hz5Var) throws FileNotFoundException {
        if (!qu4.m8962r(hz5Var)) {
            bf2.m1143n(hz5Var, "file not found: ");
            return null;
        }
        String strM6364O = m6364O(hz5Var);
        Iterator it = ((List) this.f18385m.getValue()).iterator();
        while (it.hasNext()) {
            ox5 ox5Var = (ox5) it.next();
            try {
                return ((ku2) ox5Var.f26456i).mo3975H(((hz5) ox5Var.f26457j).m4804e(strM6364O));
            } catch (FileNotFoundException unused) {
            }
        }
        bf2.m1143n(hz5Var, "file not found: ");
        return null;
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: J */
    public final fb8 mo3976J(hz5 hz5Var, boolean z) throws IOException {
        hz5Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: K */
    public final ze8 mo3977K(hz5 hz5Var) throws IOException {
        hz5Var.getClass();
        if (!qu4.m8962r(hz5Var)) {
            bf2.m1143n(hz5Var, "file not found: ");
            return null;
        }
        hz5 hz5Var2 = f18382n;
        hz5Var2.getClass();
        URL resource = this.f18383k.getResource(AbstractC0151e.m2712a(hz5Var2, hz5Var, false).m4803d(hz5Var2).f13544i.m6017r());
        if (resource == null) {
            bf2.m1143n(hz5Var, "file not found: ");
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return m15.m7036A(inputStream);
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: f */
    public final void mo3978f(hz5 hz5Var, hz5 hz5Var2) throws IOException {
        hz5Var.getClass();
        hz5Var2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: p */
    public final void mo3980p(hz5 hz5Var, boolean z) throws IOException {
        hz5Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: w */
    public final List mo3981w(hz5 hz5Var) throws FileNotFoundException {
        hz5Var.getClass();
        String strM6364O = m6364O(hz5Var);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (ox5 ox5Var : (List) this.f18385m.getValue()) {
            ku2 ku2Var = (ku2) ox5Var.f26456i;
            hz5 hz5Var2 = (hz5) ox5Var.f26457j;
            try {
                List listMo3981w = ku2Var.mo3981w(hz5Var2.m4804e(strM6364O));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo3981w) {
                    if (qu4.m8962r((hz5) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(qu4.m8965u((hz5) obj2, hz5Var2));
                }
                xb1.m12045Y(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return xb1.m12040T0(linkedHashSet);
        }
        bf2.m1143n(hz5Var, "file not found: ");
        return null;
    }

    @Override // p000.ku2
    /* JADX INFO: renamed from: y */
    public final List mo5839y(hz5 hz5Var) {
        hz5Var.getClass();
        String strM6364O = m6364O(hz5Var);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((List) this.f18385m.getValue()).iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            ox5 ox5Var = (ox5) it.next();
            ku2 ku2Var = (ku2) ox5Var.f26456i;
            hz5 hz5Var2 = (hz5) ox5Var.f26457j;
            List listMo5839y = ku2Var.mo5839y(hz5Var2.m4804e(strM6364O));
            if (listMo5839y != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listMo5839y) {
                    if (qu4.m8962r((hz5) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    arrayList3.add(qu4.m8965u((hz5) obj2, hz5Var2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                xb1.m12045Y(linkedHashSet, arrayList);
                z = true;
            }
        }
        if (z) {
            return xb1.m12040T0(linkedHashSet);
        }
        return null;
    }
}
