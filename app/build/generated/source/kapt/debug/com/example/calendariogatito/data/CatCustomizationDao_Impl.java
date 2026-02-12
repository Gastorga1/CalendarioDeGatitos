package com.example.calendariogatito.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.calendariogatito.model.CatCustomization;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CatCustomizationDao_Impl implements CatCustomizationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CatCustomization> __insertionAdapterOfCatCustomization;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<CatCustomization> __updateAdapterOfCatCustomization;

  private final SharedSQLiteStatement __preparedStmtOfAddPoints;

  private final SharedSQLiteStatement __preparedStmtOfSpendPoints;

  public CatCustomizationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCatCustomization = new EntityInsertionAdapter<CatCustomization>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `cat_customization` (`id`,`points`,`selectedSkin`,`selectedHat`,`selectedAccessory`,`unlockedSkins`,`unlockedHats`,`unlockedAccessories`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @Nullable final CatCustomization entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPoints());
        if (entity.getSelectedSkin() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getSelectedSkin());
        }
        if (entity.getSelectedHat() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getSelectedHat());
        }
        if (entity.getSelectedAccessory() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getSelectedAccessory());
        }
        final String _tmp = __converters.fromStringList(entity.getUnlockedSkins());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        final String _tmp_1 = __converters.fromStringList(entity.getUnlockedHats());
        if (_tmp_1 == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp_1);
        }
        final String _tmp_2 = __converters.fromStringList(entity.getUnlockedAccessories());
        if (_tmp_2 == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, _tmp_2);
        }
      }
    };
    this.__updateAdapterOfCatCustomization = new EntityDeletionOrUpdateAdapter<CatCustomization>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `cat_customization` SET `id` = ?,`points` = ?,`selectedSkin` = ?,`selectedHat` = ?,`selectedAccessory` = ?,`unlockedSkins` = ?,`unlockedHats` = ?,`unlockedAccessories` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @Nullable final CatCustomization entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPoints());
        if (entity.getSelectedSkin() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getSelectedSkin());
        }
        if (entity.getSelectedHat() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getSelectedHat());
        }
        if (entity.getSelectedAccessory() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getSelectedAccessory());
        }
        final String _tmp = __converters.fromStringList(entity.getUnlockedSkins());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        final String _tmp_1 = __converters.fromStringList(entity.getUnlockedHats());
        if (_tmp_1 == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp_1);
        }
        final String _tmp_2 = __converters.fromStringList(entity.getUnlockedAccessories());
        if (_tmp_2 == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, _tmp_2);
        }
        statement.bindLong(9, entity.getId());
      }
    };
    this.__preparedStmtOfAddPoints = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE cat_customization SET points = points + ? WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfSpendPoints = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE cat_customization SET points = points - ? WHERE id = 1";
        return _query;
      }
    };
  }

  @Override
  public Object insertCatCustomization(final CatCustomization catCustomization,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCatCustomization.insert(catCustomization);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateCatCustomization(final CatCustomization catCustomization,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCatCustomization.handle(catCustomization);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object addPoints(final int pointsToAdd, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfAddPoints.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, pointsToAdd);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfAddPoints.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object spendPoints(final int pointsToSpend, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSpendPoints.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, pointsToSpend);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfSpendPoints.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<CatCustomization> getCatCustomization() {
    final String _sql = "SELECT * FROM cat_customization WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cat_customization"}, new Callable<CatCustomization>() {
      @Override
      @Nullable
      public CatCustomization call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
          final int _cursorIndexOfSelectedSkin = CursorUtil.getColumnIndexOrThrow(_cursor, "selectedSkin");
          final int _cursorIndexOfSelectedHat = CursorUtil.getColumnIndexOrThrow(_cursor, "selectedHat");
          final int _cursorIndexOfSelectedAccessory = CursorUtil.getColumnIndexOrThrow(_cursor, "selectedAccessory");
          final int _cursorIndexOfUnlockedSkins = CursorUtil.getColumnIndexOrThrow(_cursor, "unlockedSkins");
          final int _cursorIndexOfUnlockedHats = CursorUtil.getColumnIndexOrThrow(_cursor, "unlockedHats");
          final int _cursorIndexOfUnlockedAccessories = CursorUtil.getColumnIndexOrThrow(_cursor, "unlockedAccessories");
          final CatCustomization _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpPoints;
            _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
            final String _tmpSelectedSkin;
            if (_cursor.isNull(_cursorIndexOfSelectedSkin)) {
              _tmpSelectedSkin = null;
            } else {
              _tmpSelectedSkin = _cursor.getString(_cursorIndexOfSelectedSkin);
            }
            final String _tmpSelectedHat;
            if (_cursor.isNull(_cursorIndexOfSelectedHat)) {
              _tmpSelectedHat = null;
            } else {
              _tmpSelectedHat = _cursor.getString(_cursorIndexOfSelectedHat);
            }
            final String _tmpSelectedAccessory;
            if (_cursor.isNull(_cursorIndexOfSelectedAccessory)) {
              _tmpSelectedAccessory = null;
            } else {
              _tmpSelectedAccessory = _cursor.getString(_cursorIndexOfSelectedAccessory);
            }
            final List<String> _tmpUnlockedSkins;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfUnlockedSkins)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfUnlockedSkins);
            }
            _tmpUnlockedSkins = __converters.toStringList(_tmp);
            final List<String> _tmpUnlockedHats;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfUnlockedHats)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfUnlockedHats);
            }
            _tmpUnlockedHats = __converters.toStringList(_tmp_1);
            final List<String> _tmpUnlockedAccessories;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfUnlockedAccessories)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfUnlockedAccessories);
            }
            _tmpUnlockedAccessories = __converters.toStringList(_tmp_2);
            _result = new CatCustomization(_tmpId,_tmpPoints,_tmpSelectedSkin,_tmpSelectedHat,_tmpSelectedAccessory,_tmpUnlockedSkins,_tmpUnlockedHats,_tmpUnlockedAccessories);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getCatCustomizationSync(final Continuation<? super CatCustomization> $completion) {
    final String _sql = "SELECT * FROM cat_customization WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CatCustomization>() {
      @Override
      @Nullable
      public CatCustomization call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
          final int _cursorIndexOfSelectedSkin = CursorUtil.getColumnIndexOrThrow(_cursor, "selectedSkin");
          final int _cursorIndexOfSelectedHat = CursorUtil.getColumnIndexOrThrow(_cursor, "selectedHat");
          final int _cursorIndexOfSelectedAccessory = CursorUtil.getColumnIndexOrThrow(_cursor, "selectedAccessory");
          final int _cursorIndexOfUnlockedSkins = CursorUtil.getColumnIndexOrThrow(_cursor, "unlockedSkins");
          final int _cursorIndexOfUnlockedHats = CursorUtil.getColumnIndexOrThrow(_cursor, "unlockedHats");
          final int _cursorIndexOfUnlockedAccessories = CursorUtil.getColumnIndexOrThrow(_cursor, "unlockedAccessories");
          final CatCustomization _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpPoints;
            _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
            final String _tmpSelectedSkin;
            if (_cursor.isNull(_cursorIndexOfSelectedSkin)) {
              _tmpSelectedSkin = null;
            } else {
              _tmpSelectedSkin = _cursor.getString(_cursorIndexOfSelectedSkin);
            }
            final String _tmpSelectedHat;
            if (_cursor.isNull(_cursorIndexOfSelectedHat)) {
              _tmpSelectedHat = null;
            } else {
              _tmpSelectedHat = _cursor.getString(_cursorIndexOfSelectedHat);
            }
            final String _tmpSelectedAccessory;
            if (_cursor.isNull(_cursorIndexOfSelectedAccessory)) {
              _tmpSelectedAccessory = null;
            } else {
              _tmpSelectedAccessory = _cursor.getString(_cursorIndexOfSelectedAccessory);
            }
            final List<String> _tmpUnlockedSkins;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfUnlockedSkins)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfUnlockedSkins);
            }
            _tmpUnlockedSkins = __converters.toStringList(_tmp);
            final List<String> _tmpUnlockedHats;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfUnlockedHats)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfUnlockedHats);
            }
            _tmpUnlockedHats = __converters.toStringList(_tmp_1);
            final List<String> _tmpUnlockedAccessories;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfUnlockedAccessories)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfUnlockedAccessories);
            }
            _tmpUnlockedAccessories = __converters.toStringList(_tmp_2);
            _result = new CatCustomization(_tmpId,_tmpPoints,_tmpSelectedSkin,_tmpSelectedHat,_tmpSelectedAccessory,_tmpUnlockedSkins,_tmpUnlockedHats,_tmpUnlockedAccessories);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
