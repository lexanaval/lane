package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u2a extends c3a {

    /* JADX INFO: renamed from: i */
    public final r1a f35030i;

    /* JADX INFO: renamed from: j */
    public final int f35031j;

    public u2a(r1a r1aVar) throws eb1 {
        r1aVar.getClass();
        this.f35030i = r1aVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            r1a r1aVar2 = this.f35030i;
            if (i >= r1aVar2.f29792n) {
                break;
            }
            int iMo1551b = ((c3a) r1aVar2.get(i)).mo1551b();
            if (i2 < iMo1551b) {
                i2 = iMo1551b;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.f35031j = i3;
        if (i3 > 8) {
            throw new eb1("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // p000.c3a
    /* JADX INFO: renamed from: b */
    public final int mo1551b() {
        return this.f35031j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        r1a r1aVar = this.f35030i;
        int i = r1aVar.f29792n;
        c3a c3aVar = (c3a) obj;
        int iMo100a = c3aVar.mo100a();
        int iM1549d = c3a.m1549d((byte) -128);
        if (iM1549d != iMo100a) {
            return iM1549d - c3aVar.mo100a();
        }
        r1a r1aVar2 = ((u2a) c3aVar).f35030i;
        int i2 = r1aVar2.f29792n;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int iCompareTo = ((c3a) r1aVar.get(i3)).compareTo((c3a) r1aVar2.get(i3));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u2a.class != obj.getClass()) {
            return false;
        }
        return this.f35030i.equals(((u2a) obj).f35030i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(c3a.m1549d((byte) -128)), this.f35030i});
    }

    public final String toString() {
        r1a r1aVar = this.f35030i;
        if (r1aVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = r1aVar.f29792n;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((c3a) r1aVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(kj7.m6318d(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(kj7.m6318d(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
