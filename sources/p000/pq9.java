package p000;

import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pq9 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public int f27695k;

    /* JADX INFO: renamed from: l */
    public int f27696l;

    /* JADX INFO: renamed from: m */
    public boolean f27697m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ nn1 f27698n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ nm2 f27699o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq9(nm2 nm2Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27699o = nm2Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((pq9) mo6u((nn1) obj2, (b48) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        pq9 pq9Var = new pq9(this.f27699o, nn1Var);
        pq9Var.f27698n = (nn1) obj;
        return pq9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        int length;
        int i;
        Object rg2Var;
        Node node = (Node) this.f27699o.f30433j;
        b48 b48Var = (b48) this.f27698n;
        boolean z = this.f27697m;
        if (!z) {
            yy4.m12769w(obj);
            length = node.getChildNodes().getLength();
            i = 0;
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            length = this.f27696l;
            int i2 = this.f27695k;
            yy4.m12769w(obj);
            i = i2 + 1;
        }
        if (i >= length) {
            return dc9.f5870a;
        }
        node.getChildNodes().getLength();
        Node nodeItem = node.getChildNodes().item(i);
        if (nodeItem instanceof Element) {
            rg2Var = new nm2((Element) nodeItem);
        } else {
            nodeItem.getClass();
            rg2Var = new rg2(nodeItem, (byte) 15);
        }
        this.f27698n = b48Var;
        this.f27695k = i;
        this.f27696l = length;
        this.f27697m = true;
        b48Var.m912d(this, rg2Var);
        return ap1.f1423i;
    }
}
