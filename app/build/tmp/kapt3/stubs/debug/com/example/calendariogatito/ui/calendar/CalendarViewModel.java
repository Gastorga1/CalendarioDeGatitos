package com.example.calendariogatito.ui.calendar;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u000fJ\u000e\u0010&\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#J\b\u0010\'\u001a\u00020\u0019H\u0002J\b\u0010(\u001a\u00020\u0019H\u0002J\u000e\u0010)\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000bJ\u000e\u0010*\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u000fR\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013\u00a8\u0006+"}, d2 = {"Lcom/example/calendariogatito/ui/calendar/CalendarViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/example/calendariogatito/repository/AppRepository;", "notificationScheduler", "Lcom/example/calendariogatito/notifications/NotificationScheduler;", "(Lcom/example/calendariogatito/repository/AppRepository;Lcom/example/calendariogatito/notifications/NotificationScheduler;)V", "_catCustomization", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/calendariogatito/model/CatCustomization;", "_selectedDate", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "_tasks", "", "Lcom/example/calendariogatito/model/Task;", "catCustomization", "Lkotlinx/coroutines/flow/StateFlow;", "getCatCustomization", "()Lkotlinx/coroutines/flow/StateFlow;", "selectedDate", "getSelectedDate", "tasks", "getTasks", "addTask", "", "title", "", "description", "date", "", "importance", "Lcom/example/calendariogatito/model/TaskImportance;", "completeTask", "taskId", "", "deleteTask", "task", "ignoreTask", "loadCatCustomization", "loadTasksForSelectedDate", "selectDate", "updateTask", "app_debug"})
public final class CalendarViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.example.calendariogatito.repository.AppRepository repository = null;
    @org.jetbrains.annotations.NotNull
    private final com.example.calendariogatito.notifications.NotificationScheduler notificationScheduler = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Calendar> _selectedDate = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.Calendar> selectedDate = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.example.calendariogatito.model.Task>> _tasks = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.calendariogatito.model.Task>> tasks = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.calendariogatito.model.CatCustomization> _catCustomization = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.example.calendariogatito.model.CatCustomization> catCustomization = null;
    
    public CalendarViewModel(@org.jetbrains.annotations.NotNull
    com.example.calendariogatito.repository.AppRepository repository, @org.jetbrains.annotations.NotNull
    com.example.calendariogatito.notifications.NotificationScheduler notificationScheduler) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.Calendar> getSelectedDate() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.calendariogatito.model.Task>> getTasks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.example.calendariogatito.model.CatCustomization> getCatCustomization() {
        return null;
    }
    
    private final void loadTasksForSelectedDate() {
    }
    
    private final void loadCatCustomization() {
    }
    
    public final void selectDate(@org.jetbrains.annotations.NotNull
    java.util.Calendar date) {
    }
    
    public final void addTask(@org.jetbrains.annotations.NotNull
    java.lang.String title, @org.jetbrains.annotations.NotNull
    java.lang.String description, long date, @org.jetbrains.annotations.NotNull
    com.example.calendariogatito.model.TaskImportance importance) {
    }
    
    public final void updateTask(@org.jetbrains.annotations.NotNull
    com.example.calendariogatito.model.Task task) {
    }
    
    public final void deleteTask(@org.jetbrains.annotations.NotNull
    com.example.calendariogatito.model.Task task) {
    }
    
    public final void completeTask(int taskId) {
    }
    
    public final void ignoreTask(int taskId) {
    }
}