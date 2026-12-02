package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n23 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: i */
    public final w23 f23140i;

    public n23(w23 w23Var) {
        this.f23140i = w23Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        d33 d33VarM11296g;
        boolean zEquals = m23.class.getName().equals(str);
        w23 w23Var = this.f23140i;
        if (zEquals) {
            return new m23(context, attributeSet, w23Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wd7.f38598a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = j23.class.isAssignableFrom(q23.m8629b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    j23 j23VarM11267C = resourceId != -1 ? w23Var.m11267C(resourceId) : null;
                    if (j23VarM11267C == null && string != null) {
                        s58 s58Var = w23Var.f38005c;
                        ArrayList arrayList = (ArrayList) s58Var.f31635j;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                j23 j23Var = (j23) arrayList.get(size);
                                if (j23Var != null && string.equals(j23Var.f15570H)) {
                                    j23VarM11267C = j23Var;
                                    break;
                                }
                                size--;
                            } else {
                                Iterator it = ((HashMap) s58Var.f31636k).values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        j23VarM11267C = null;
                                        break;
                                    }
                                    d33 d33Var = (d33) it.next();
                                    if (d33Var != null) {
                                        j23 j23Var2 = d33Var.f5427c;
                                        if (string.equals(j23Var2.f15570H)) {
                                            j23VarM11267C = j23Var2;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (j23VarM11267C == null && id != -1) {
                        j23VarM11267C = w23Var.m11267C(id);
                    }
                    if (j23VarM11267C == null) {
                        q23 q23VarM11270G = w23Var.m11270G();
                        context.getClassLoader();
                        j23VarM11267C = q23VarM11270G.m8631a(attributeValue);
                        j23VarM11267C.f15602v = true;
                        j23VarM11267C.f15568F = resourceId != 0 ? resourceId : id;
                        j23VarM11267C.f15569G = id;
                        j23VarM11267C.f15570H = string;
                        j23VarM11267C.f15603w = true;
                        j23VarM11267C.f15564B = w23Var;
                        l23 l23Var = w23Var.f38025w;
                        j23VarM11267C.f15565C = l23Var;
                        SignInHubActivity signInHubActivity = l23Var.f18990w;
                        j23VarM11267C.f15575M = true;
                        if ((l23Var == null ? null : l23Var.f18989v) != null) {
                            j23VarM11267C.f15575M = true;
                        }
                        d33VarM11296g = w23Var.m11286a(j23VarM11267C);
                        if (w23.m11260J(2)) {
                            Log.v("FragmentManager", "Fragment " + j23VarM11267C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (j23VarM11267C.f15603w) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        j23VarM11267C.f15603w = true;
                        j23VarM11267C.f15564B = w23Var;
                        l23 l23Var2 = w23Var.f38025w;
                        j23VarM11267C.f15565C = l23Var2;
                        SignInHubActivity signInHubActivity2 = l23Var2.f18990w;
                        j23VarM11267C.f15575M = true;
                        if ((l23Var2 == null ? null : l23Var2.f18989v) != null) {
                            j23VarM11267C.f15575M = true;
                        }
                        d33VarM11296g = w23Var.m11296g(j23VarM11267C);
                        if (w23.m11260J(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + j23VarM11267C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    e33 e33Var = f33.f8776a;
                    f33.m3298b(new b33(j23VarM11267C, "Attempting to use <fragment> tag to add fragment " + j23VarM11267C + " to container " + viewGroup));
                    f33.m3297a(j23VarM11267C).getClass();
                    j23VarM11267C.f15576N = viewGroup;
                    d33VarM11296g.m2207j();
                    d33VarM11296g.m2206i();
                    fr2.m3619r(ml1.m7224l("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
