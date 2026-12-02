package p000;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a15 extends AbstractC0854x {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38i;

    /* JADX INFO: renamed from: j */
    public final Object f39j;

    public /* synthetic */ a15(Object obj, byte b) {
        this.f38i = b;
        this.f39j = obj;
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        byte b = this.f38i;
        Object obj = this.f39j;
        switch (b) {
            case 0:
                return ((b15) obj).f1950a.groupCount() + 1;
            default:
                return ((o16) obj).f24676j;
        }
    }

    /* JADX INFO: renamed from: c */
    public final y05 m35c(int i) {
        Matcher matcher = ((b15) this.f39j).f1950a;
        s04 s04VarM7740D = nv4.m7740D(matcher.start(i), matcher.end(i));
        if (s04VarM7740D.f28185i < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        strGroup.getClass();
        return new y05(strGroup, s04VarM7740D);
    }

    @Override // p000.AbstractC0854x, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f38i) {
            case 0:
                if (obj == null ? true : obj instanceof y05) {
                    return super.contains((y05) obj);
                }
                return false;
            default:
                return ((o16) this.f39j).containsValue(obj);
        }
    }

    @Override // p000.AbstractC0854x, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f38i) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f38i) {
            case 0:
                byte b = 1;
                return new q79(new r79(new q00(zl5.m13045x(this), b), new oy4(this, b)));
            default:
                s89 s89Var = ((o16) this.f39j).f24675i;
                t89[] t89VarArr = new t89[8];
                for (int i = 0; i < 8; i++) {
                    t89VarArr[i] = new u89((byte) 2);
                }
                return new w16(s89Var, t89VarArr);
        }
    }
}
