package com.example.calendariogatito.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\'J\u0013\u0010\n\u001a\u0004\u0018\u00010\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0012"}, d2 = {"Lcom/example/calendariogatito/data/CatCustomizationDao;", "", "addPoints", "", "pointsToAdd", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCatCustomization", "Lkotlinx/coroutines/flow/Flow;", "Lcom/example/calendariogatito/model/CatCustomization;", "getCatCustomizationSync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCatCustomization", "catCustomization", "(Lcom/example/calendariogatito/model/CatCustomization;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spendPoints", "pointsToSpend", "updateCatCustomization", "app_debug"})
@androidx.room.Dao
public abstract interface CatCustomizationDao {
    
    @androidx.room.Query(value = "SELECT * FROM cat_customization WHERE id = 1")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.example.calendariogatito.model.CatCustomization> getCatCustomization();
    
    @androidx.room.Query(value = "SELECT * FROM cat_customization WHERE id = 1")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getCatCustomizationSync(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.example.calendariogatito.model.CatCustomization> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertCatCustomization(@org.jetbrains.annotations.NotNull
    com.example.calendariogatito.model.CatCustomization catCustomization, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updateCatCustomization(@org.jetbrains.annotations.NotNull
    com.example.calendariogatito.model.CatCustomization catCustomization, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE cat_customization SET points = points + :pointsToAdd WHERE id = 1")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object addPoints(int pointsToAdd, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE cat_customization SET points = points - :pointsToSpend WHERE id = 1")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object spendPoints(int pointsToSpend, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}