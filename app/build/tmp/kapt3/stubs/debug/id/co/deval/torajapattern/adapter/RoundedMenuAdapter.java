package id.co.deval.torajapattern.adapter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0014\u0015B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0014\u0010\u0013\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lid/co/deval/torajapattern/adapter/RoundedMenuAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onClickListener", "Lid/co/deval/torajapattern/adapter/RoundedMenuAdapter$OnItemClickListener;", "(Lid/co/deval/torajapattern/adapter/RoundedMenuAdapter$OnItemClickListener;)V", "menus", "", "", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setMenus", "OnItemClickListener", "RoundedMenuViewHolder", "app_debug"})
public final class RoundedMenuAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<androidx.recyclerview.widget.RecyclerView.ViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private id.co.deval.torajapattern.adapter.RoundedMenuAdapter.OnItemClickListener onClickListener;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<java.lang.String> menus;
    
    public RoundedMenuAdapter(@org.jetbrains.annotations.NotNull()
    id.co.deval.torajapattern.adapter.RoundedMenuAdapter.OnItemClickListener onClickListener) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    androidx.recyclerview.widget.RecyclerView.ViewHolder holder, int position) {
    }
    
    public final void setMenus(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> menus) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a8\u0006\u0007"}, d2 = {"Lid/co/deval/torajapattern/adapter/RoundedMenuAdapter$OnItemClickListener;", "", "onItemClick", "", "position", "", "size", "app_debug"})
    public static abstract interface OnItemClickListener {
        
        public abstract void onItemClick(int position, int size);
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u00a8\u0006\b"}, d2 = {"Lid/co/deval/torajapattern/adapter/RoundedMenuAdapter$RoundedMenuViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/co/deval/torajapattern/databinding/ItemRvFirstMenuBinding;", "(Lid/co/deval/torajapattern/databinding/ItemRvFirstMenuBinding;)V", "getBinding", "()Lid/co/deval/torajapattern/databinding/ItemRvFirstMenuBinding;", "setBinding", "app_debug"})
    public static final class RoundedMenuViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private id.co.deval.torajapattern.databinding.ItemRvFirstMenuBinding binding;
        
        public RoundedMenuViewHolder(@org.jetbrains.annotations.NotNull()
        id.co.deval.torajapattern.databinding.ItemRvFirstMenuBinding binding) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull()
        public final id.co.deval.torajapattern.databinding.ItemRvFirstMenuBinding getBinding() {
            return null;
        }
        
        public final void setBinding(@org.jetbrains.annotations.NotNull()
        id.co.deval.torajapattern.databinding.ItemRvFirstMenuBinding p0) {
        }
    }
}