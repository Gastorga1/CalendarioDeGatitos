package com.example.calendariogatito.ui.calendar;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\u001a\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\tH\u0002J\b\u0010\u001e\u001a\u00020\u000fH\u0002J\b\u0010\u001f\u001a\u00020\u000fH\u0002J\b\u0010 \u001a\u00020\u000fH\u0002J\b\u0010!\u001a\u00020\u000fH\u0002J\b\u0010\"\u001a\u00020\u000fH\u0002J\b\u0010#\u001a\u00020\u000fH\u0002J\b\u0010$\u001a\u00020\u000fH\u0002J\b\u0010%\u001a\u00020\u000fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Lcom/example/calendariogatito/ui/calendar/AddTaskDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "_binding", "Lcom/example/calendariogatito/databinding/DialogAddTaskBinding;", "binding", "getBinding", "()Lcom/example/calendariogatito/databinding/DialogAddTaskBinding;", "editingTask", "Lcom/example/calendariogatito/model/Task;", "selectedDate", "Ljava/util/Calendar;", "viewModel", "Lcom/example/calendariogatito/ui/calendar/CalendarViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onStart", "onViewCreated", "view", "populateTaskData", "task", "saveTask", "setupListeners", "setupViewModel", "setupViews", "showDatePicker", "showTimePicker", "updateDateButton", "updateTimeButton", "Companion", "app_debug"})
public final class AddTaskDialog extends androidx.fragment.app.DialogFragment {
    @org.jetbrains.annotations.Nullable
    private com.example.calendariogatito.databinding.DialogAddTaskBinding _binding;
    private com.example.calendariogatito.ui.calendar.CalendarViewModel viewModel;
    @org.jetbrains.annotations.NotNull
    private java.util.Calendar selectedDate;
    @org.jetbrains.annotations.Nullable
    private com.example.calendariogatito.model.Task editingTask;
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String ARG_TASK = "task";
    @org.jetbrains.annotations.NotNull
    public static final com.example.calendariogatito.ui.calendar.AddTaskDialog.Companion Companion = null;
    
    public AddTaskDialog() {
        super();
    }
    
    private final com.example.calendariogatito.databinding.DialogAddTaskBinding getBinding() {
        return null;
    }
    
    @java.lang.Override
    public void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override
    public void onViewCreated(@org.jetbrains.annotations.NotNull
    android.view.View view, @org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupViewModel() {
    }
    
    private final void setupViews() {
    }
    
    private final void setupListeners() {
    }
    
    private final void showDatePicker() {
    }
    
    private final void showTimePicker() {
    }
    
    private final void updateDateButton() {
    }
    
    private final void updateTimeButton() {
    }
    
    private final void saveTask() {
    }
    
    private final void populateTaskData(com.example.calendariogatito.model.Task task) {
    }
    
    @java.lang.Override
    public void onDestroyView() {
    }
    
    @java.lang.Override
    public void onStart() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/example/calendariogatito/ui/calendar/AddTaskDialog$Companion;", "", "()V", "ARG_TASK", "", "newInstance", "Lcom/example/calendariogatito/ui/calendar/AddTaskDialog;", "task", "Lcom/example/calendariogatito/model/Task;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.example.calendariogatito.ui.calendar.AddTaskDialog newInstance(@org.jetbrains.annotations.NotNull
        com.example.calendariogatito.model.Task task) {
            return null;
        }
    }
}