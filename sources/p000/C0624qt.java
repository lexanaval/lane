package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: qt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0624qt implements Appendable {

    /* JADX INFO: renamed from: i */
    public final StringBuilder f29308i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f29309j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f29310k;

    public C0624qt() {
        this.f29308i = new StringBuilder(16);
        this.f29309j = new ArrayList();
        this.f29310k = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m8929a(C0699st c0699st) {
        StringBuilder sb = this.f29308i;
        int length = sb.length();
        sb.append(c0699st.f32825j);
        List list = c0699st.f32824i;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C0662rt c0662rt = (C0662rt) list.get(i);
                this.f29310k.add(new C0587pt(c0662rt.f31101b + length, c0662rt.f31102c + length, c0662rt.f31100a, c0662rt.f31103d));
            }
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        boolean z = charSequence instanceof C0699st;
        StringBuilder sb = this.f29308i;
        if (!z) {
            sb.append(charSequence, i, i2);
            return this;
        }
        C0699st c0699st = (C0699st) charSequence;
        int length = sb.length();
        sb.append((CharSequence) c0699st.f32825j, i, i2);
        List listM10364a = AbstractC0736tt.m10364a(c0699st, i, i2, null);
        if (listM10364a != null) {
            int size = listM10364a.size();
            for (int i3 = 0; i3 < size; i3++) {
                C0662rt c0662rt = (C0662rt) listM10364a.get(i3);
                this.f29310k.add(new C0587pt(c0662rt.f31101b + length, c0662rt.f31102c + length, c0662rt.f31100a, c0662rt.f31103d));
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m8930b(String str) {
        this.f29308i.append(str);
    }

    /* JADX INFO: renamed from: c */
    public final void m8931c(int i) {
        ArrayList arrayList = this.f29309j;
        if (i >= arrayList.size()) {
            ty3.m10582b(i + " should be less than " + arrayList.size());
        }
        while (arrayList.size() - 1 >= i) {
            if (arrayList.isEmpty()) {
                ty3.m10582b("Nothing to pop.");
            }
            ((C0587pt) arrayList.remove(arrayList.size() - 1)).f27800c = this.f29308i.length();
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m8932d(ff8 ff8Var) {
        C0587pt c0587pt = new C0587pt(ff8Var, this.f29308i.length(), 0, 12);
        ArrayList arrayList = this.f29309j;
        arrayList.add(c0587pt);
        this.f29310k.add(c0587pt);
        return arrayList.size() - 1;
    }

    /* JADX INFO: renamed from: e */
    public final C0699st m8933e() {
        StringBuilder sb = this.f29308i;
        String string = sb.toString();
        ArrayList arrayList = this.f29310k;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(((C0587pt) arrayList.get(i)).m8495a(sb.length()));
        }
        return new C0699st(string, arrayList2);
    }

    public C0624qt(C0699st c0699st) {
        this();
        m8929a(c0699st);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C0699st) {
            m8929a((C0699st) charSequence);
            return this;
        }
        this.f29308i.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.f29308i.append(c);
        return this;
    }
}
