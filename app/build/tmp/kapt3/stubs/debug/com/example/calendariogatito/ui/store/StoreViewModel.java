package com.example.calendariogatito.ui.store;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001dJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dJ\b\u0010!\u001a\u00020\u001aH\u0002J\u000e\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\fR\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000e\u00a8\u0006$"}, d2 = {"Lcom/example/calendariogatito/ui/store/StoreViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/example/calendariogatito/repository/AppRepository;", "(Lcom/example/calendariogatito/repository/AppRepository;)V", "_catCustomization", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/calendariogatito/model/CatCustomization;", "_purchaseResult", "Lcom/example/calendariogatito/ui/store/PurchaseResult;", "accessories", "", "Lcom/example/calendariogatito/model/CatItem;", "getAccessories", "()Ljava/util/List;", "catCustomization", "Lkotlinx/coroutines/flow/StateFlow;", "getCatCustomization", "()Lkotlinx/coroutines/flow/StateFlow;", "hats", "getHats", "purchaseResult", "getPurchaseResult", "skins", "getSkins", "clearPurchaseResult", "", "equipItem", "itemId", "", "itemType", "isItemUnlocked", "", "loadCatCustomization", "purchaseItem", "item", "app_debug"})
public final class StoreViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.example.calendariogatito.repository.AppRepository repository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.calendariogatito.model.CatCustomization> _catCustomization = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.example.calendariogatito.model.CatCustomization> catCustomization = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.calendariogatito.ui.store.PurchaseResult> _purchaseResult = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.example.calendariogatito.ui.store.PurchaseResult> purchaseResult = null;
    @org.jetbrains.annotations.NotNull
    private final java.util.List<com.example.calendariogatito.model.CatItem> skins = null;
    @org.jetbrains.annotations.NotNull
    private final java.util.List<com.example.calendariogatito.model.CatItem> hats = null;
    @org.jetbrains.annotations.NotNull
    private final java.util.List<com.example.calendariogatito.model.CatItem> accessories = null;
    
    public StoreViewModel(@org.jetbrains.annotations.NotNull
    com.example.calendariogatito.repository.AppRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.example.calendariogatito.model.CatCustomization> getCatCustomization() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.example.calendariogatito.ui.store.PurchaseResult> getPurchaseResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.example.calendariogatito.model.CatItem> getSkins() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.example.calendariogatito.model.CatItem> getHats() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.example.calendariogatito.model.CatItem> getAccessories() {
        return null;
    }
    
    private final void loadCatCustomization() {
    }
    
    public final void purchaseItem(@org.jetbrains.annotations.NotNull
    com.example.calendariogatito.model.CatItem item) {
    }
    
    public final void equipItem(@org.jetbrains.annotations.Nullable
    java.lang.String itemId, @org.jetbrains.annotations.NotNull
    java.lang.String itemType) {
    }
    
    public final void clearPurchaseResult() {
    }
    
    public final boolean isItemUnlocked(@org.jetbrains.annotations.NotNull
    java.lang.String itemId, @org.jetbrains.annotations.NotNull
    java.lang.String itemType) {
        return false;
    }
}