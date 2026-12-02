package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.skiy.lane.R;
import p000.b95;
import p000.d95;
import p000.j05;
import p000.s95;
import p000.xd7;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements s95, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: i */
    public d95 f1166i;

    /* JADX INFO: renamed from: j */
    public ImageView f1167j;

    /* JADX INFO: renamed from: k */
    public RadioButton f1168k;

    /* JADX INFO: renamed from: l */
    public TextView f1169l;

    /* JADX INFO: renamed from: m */
    public CheckBox f1170m;

    /* JADX INFO: renamed from: n */
    public TextView f1171n;

    /* JADX INFO: renamed from: o */
    public ImageView f1172o;

    /* JADX INFO: renamed from: p */
    public ImageView f1173p;

    /* JADX INFO: renamed from: q */
    public LinearLayout f1174q;

    /* JADX INFO: renamed from: r */
    public final Drawable f1175r;

    /* JADX INFO: renamed from: s */
    public final int f1176s;

    /* JADX INFO: renamed from: t */
    public final Context f1177t;

    /* JADX INFO: renamed from: u */
    public boolean f1178u;

    /* JADX INFO: renamed from: v */
    public final Drawable f1179v;

    /* JADX INFO: renamed from: w */
    public final boolean f1180w;

    /* JADX INFO: renamed from: x */
    public LayoutInflater f1181x;

    /* JADX INFO: renamed from: y */
    public boolean f1182y;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j05 j05VarM5395w = j05.m5395w(getContext(), attributeSet, xd7.f40167n, R.attr.listMenuViewStyle);
        this.f1175r = j05VarM5395w.m5404i(5);
        TypedArray typedArray = (TypedArray) j05VarM5395w.f15463k;
        this.f1176s = typedArray.getResourceId(1, -1);
        this.f1178u = typedArray.getBoolean(7, false);
        this.f1177t = context;
        this.f1179v = j05VarM5395w.m5404i(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f1180w = typedArrayObtainStyledAttributes.hasValue(0);
        j05VarM5395w.m5396A();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        LayoutInflater layoutInflater = this.f1181x;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.f1181x = layoutInflaterFrom;
        return layoutInflaterFrom;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f1172o;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    @Override // p000.s95
    /* JADX INFO: renamed from: a */
    public final void mo433a(d95 d95Var) {
        boolean z;
        int i;
        String string;
        this.f1166i = d95Var;
        boolean zIsVisible = d95Var.isVisible();
        b95 b95Var = d95Var.f5725n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(d95Var.f5716e);
        setCheckable(d95Var.isCheckable());
        if (b95Var.mo988n()) {
            if ((b95Var.mo987m() ? d95Var.f5721j : d95Var.f5719h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        b95Var.mo987m();
        if (z) {
            d95 d95Var2 = this.f1166i;
            b95 b95Var2 = d95Var2.f5725n;
            if (b95Var2.mo988n()) {
                i = (b95Var2.mo987m() ? d95Var2.f5721j : d95Var2.f5719h) == 0 ? 8 : 0;
            }
        }
        if (i == 0) {
            TextView textView = this.f1171n;
            d95 d95Var3 = this.f1166i;
            b95 b95Var3 = d95Var3.f5725n;
            Context context = b95Var3.f2317a;
            char c = b95Var3.mo987m() ? d95Var3.f5721j : d95Var3.f5719h;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i2 = b95Var3.mo987m() ? d95Var3.f5722k : d95Var3.f5720i;
                d95.m2281a(sb, i2, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                d95.m2281a(sb, i2, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                d95.m2281a(sb, i2, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                d95.m2281a(sb, i2, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                d95.m2281a(sb, i2, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                d95.m2281a(sb, i2, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (c == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f1171n.getVisibility() != i) {
            this.f1171n.setVisibility(i);
        }
        setIcon(d95Var.getIcon());
        setEnabled(d95Var.isEnabled());
        setSubMenuArrowVisible(d95Var.hasSubMenu());
        setContentDescription(d95Var.f5728q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1173p;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1173p.getLayoutParams();
        rect.top = this.f1173p.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // p000.s95
    public d95 getItemData() {
        return this.f1166i;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f1175r);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f1169l = textView;
        int i = this.f1176s;
        if (i != -1) {
            textView.setTextAppearance(this.f1177t, i);
        }
        this.f1171n = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f1172o = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1179v);
        }
        this.f1173p = (ImageView) findViewById(R.id.group_divider);
        this.f1174q = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f1167j != null && this.f1178u) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1167j.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        CompoundButton compoundButton3;
        if (!z && this.f1168k == null && this.f1170m == null) {
            return;
        }
        if ((this.f1166i.f5735x & 4) != 0) {
            if (this.f1168k == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1168k = radioButton;
                LinearLayout linearLayout = this.f1174q;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1168k;
            compoundButton2 = this.f1170m;
            compoundButton3 = compoundButton2;
        } else {
            if (this.f1170m == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1170m = checkBox;
                LinearLayout linearLayout2 = this.f1174q;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1170m;
            compoundButton2 = this.f1168k;
            compoundButton3 = compoundButton;
        }
        if (!z) {
            if (compoundButton3 != null) {
                compoundButton3.setVisibility(8);
            }
            RadioButton radioButton2 = this.f1168k;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
                return;
            }
            return;
        }
        compoundButton.setChecked(this.f1166i.isChecked());
        if (compoundButton.getVisibility() != 0) {
            compoundButton.setVisibility(0);
        }
        if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
            return;
        }
        compoundButton2.setVisibility(8);
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.f1166i.f5735x & 4) != 0) {
            if (this.f1168k == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1168k = radioButton;
                LinearLayout linearLayout = this.f1174q;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1168k;
        } else {
            if (this.f1170m == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1170m = checkBox;
                LinearLayout linearLayout2 = this.f1174q;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1170m;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f1182y = z;
        this.f1178u = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f1173p;
        if (imageView != null) {
            imageView.setVisibility((this.f1180w || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        b95 b95Var = this.f1166i.f5725n;
        boolean z = this.f1182y;
        if (z || this.f1178u) {
            ImageView imageView = this.f1167j;
            if (imageView == null && drawable == null && !this.f1178u) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f1167j = imageView2;
                LinearLayout linearLayout = this.f1174q;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f1178u) {
                this.f1167j.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f1167j;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f1167j.getVisibility() != 0) {
                this.f1167j.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f1169l;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.f1169l.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.f1169l.getVisibility() != 0) {
                this.f1169l.setVisibility(0);
            }
        }
    }
}
