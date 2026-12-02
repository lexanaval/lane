package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q91 {

    /* JADX INFO: renamed from: a */
    public final String f28531a;

    /* JADX INFO: renamed from: b */
    public List f28532b = wn2.f38991i;

    /* JADX INFO: renamed from: c */
    public final ArrayList f28533c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final HashSet f28534d = new HashSet();

    /* JADX INFO: renamed from: e */
    public final ArrayList f28535e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f28536f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f28537g = new ArrayList();

    public q91(String str) {
        this.f28531a = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m8686a(String str, g48 g48Var) {
        str.getClass();
        g48Var.getClass();
        if (!this.f28534d.add(str)) {
            StringBuilder sbM8188p = ov6.m8188p("Element with name '", str, "' is already registered in ");
            sbM8188p.append(this.f28531a);
            throw new IllegalArgumentException(sbM8188p.toString().toString());
        }
        this.f28533c.add(str);
        this.f28535e.add(g48Var);
        this.f28536f.add(wn2.f38991i);
        this.f28537g.add(Boolean.FALSE);
    }
}
