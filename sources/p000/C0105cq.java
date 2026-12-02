package p000;

import android.R;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import java.util.List;

/* JADX INFO: renamed from: cq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0105cq {

    /* JADX INFO: renamed from: a */
    public final C0141dq f4927a;

    /* JADX INFO: renamed from: b */
    public final C0030aq f4928b;

    /* JADX INFO: renamed from: c */
    public final C0030aq f4929c;

    /* JADX INFO: renamed from: d */
    public final View f4930d;

    public C0105cq(C0141dq c0141dq, C0030aq c0030aq, C0030aq c0030aq2, View view) {
        this.f4927a = c0141dq;
        this.f4928b = c0030aq;
        this.f4929c = c0030aq2;
        this.f4930d = view;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2044a(Menu menu) {
        int i;
        int i2;
        ur8 ur8Var = (ur8) this.f4928b.mo240b();
        final byte b = 0;
        if (z14.m12812k(ur8Var, null)) {
            return false;
        }
        menu.clear();
        List list = ur8Var.f36059a;
        int size = list.size();
        final byte b2 = 1;
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        while (i3 < size) {
            tr8 tr8Var = (tr8) list.get(i3);
            if (tr8Var instanceof cs8) {
                i = i4 + 1;
                Object obj = tr8Var.f34580a;
                if (z14.m12812k(obj, AbstractC0021ak.f916E)) {
                    i2 = R.id.cut;
                } else if (z14.m12812k(obj, AbstractC0021ak.f917F)) {
                    i2 = R.id.copy;
                } else if (z14.m12812k(obj, AbstractC0021ak.f918G)) {
                    i2 = R.id.paste;
                } else if (z14.m12812k(obj, AbstractC0021ak.f919H)) {
                    i2 = R.id.selectAll;
                } else {
                    i2 = z14.m12812k(obj, AbstractC0021ak.f920I) ? R.id.autofill : i4;
                }
                final cs8 cs8Var = (cs8) tr8Var;
                MenuItem menuItemAdd = menu.add(i5, i2, i4, cs8Var.f5057b);
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: bq
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                        byte b3 = b;
                        Object obj2 = this;
                        Object obj3 = cs8Var;
                        switch (b3) {
                            case 0:
                                ((cs8) obj3).f5059d.mo37c(((C0105cq) obj2).f4927a);
                                break;
                            default:
                                Context context = (Context) obj3;
                                TextClassification textClassification = (TextClassification) obj2;
                                String text = textClassification.getText();
                                qu4.m8969y(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                                break;
                        }
                        return true;
                    }
                });
            } else {
                if (tr8Var instanceof js8) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        i = i4 + 1;
                        final Context context = this.f4930d.getContext();
                        js8 js8Var = (js8) tr8Var;
                        final TextClassification textClassification = js8Var.f16747b;
                        int i6 = js8Var.f16748c;
                        Drawable drawable = js8Var.f16749d;
                        if (i6 < 0) {
                            MenuItem menuItemAdd2 = menu.add(R.id.textAssist, R.id.textAssist, i4, textClassification.getLabel());
                            menuItemAdd2.setShowAsAction(2);
                            menuItemAdd2.setIcon(drawable);
                            menuItemAdd2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: bq
                                @Override // android.view.MenuItem.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                                    byte b3 = b2;
                                    Object obj2 = textClassification;
                                    Object obj3 = context;
                                    switch (b3) {
                                        case 0:
                                            ((cs8) obj3).f5059d.mo37c(((C0105cq) obj2).f4927a);
                                            break;
                                        default:
                                            Context context2 = (Context) obj3;
                                            TextClassification textClassification2 = (TextClassification) obj2;
                                            String text = textClassification2.getText();
                                            qu4.m8969y(PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification2.getIntent(), 201326592));
                                            break;
                                    }
                                    return true;
                                }
                            });
                        } else {
                            byte b3 = i6 == 0 ? (byte) 1 : b;
                            final RemoteAction remoteAction = (RemoteAction) textClassification.getActions().get(i6);
                            MenuItem menuItemAdd3 = menu.add(R.id.textAssist, b3 != 0 ? 16908353 : b, i4, remoteAction.getTitle());
                            menuItemAdd3.setShowAsAction(b3 == 0 ? 0 : 2);
                            if (drawable != null) {
                                menuItemAdd3.setIcon(drawable);
                            }
                            menuItemAdd3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: ox8
                                @Override // android.view.MenuItem.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                                    qu4.m8969y(remoteAction.getActionIntent());
                                    return true;
                                }
                            });
                        }
                    }
                } else if (tr8Var instanceof hs8) {
                    i5++;
                }
                i3++;
                b = 0;
            }
            i4 = i;
            i3++;
            b = 0;
        }
        return true;
    }
}
