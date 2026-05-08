package com.example.kashtakala.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.kashtakala.data.local.entity.Category;
import com.example.kashtakala.data.local.entity.DesignItem;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalArgumentException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class DesignDao_Impl implements DesignDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<DesignItem> __insertionAdapterOfDesignItem;

  private final SharedSQLiteStatement __preparedStmtOfToggleFavorite;

  private final SharedSQLiteStatement __preparedStmtOfIncrementViewCount;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStyleTag;

  public DesignDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDesignItem = new EntityInsertionAdapter<DesignItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `designs` (`id`,`title`,`category`,`imageUrl`,`styleTag`,`isFavorite`,`viewCount`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DesignItem entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, __Category_enumToString(entity.getCategory()));
        statement.bindString(4, entity.getImageUrl());
        if (entity.getStyleTag() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getStyleTag());
        }
        final int _tmp = entity.isFavorite() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindLong(7, entity.getViewCount());
      }
    };
    this.__preparedStmtOfToggleFavorite = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE designs SET isFavorite = NOT isFavorite WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementViewCount = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE designs SET viewCount = viewCount + 1 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateStyleTag = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE designs SET styleTag = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<DesignItem> designs,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDesignItem.insert(designs);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object toggleFavorite(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfToggleFavorite.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, id);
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
          __preparedStmtOfToggleFavorite.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementViewCount(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementViewCount.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, id);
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
          __preparedStmtOfIncrementViewCount.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStyleTag(final String id, final String tag,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStyleTag.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, tag);
        _argIndex = 2;
        _stmt.bindString(_argIndex, id);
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
          __preparedStmtOfUpdateStyleTag.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<DesignItem>> getAll() {
    final String _sql = "SELECT * FROM designs";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"designs"}, new Callable<List<DesignItem>>() {
      @Override
      @NonNull
      public List<DesignItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfStyleTag = CursorUtil.getColumnIndexOrThrow(_cursor, "styleTag");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final List<DesignItem> _result = new ArrayList<DesignItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DesignItem _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final Category _tmpCategory;
            _tmpCategory = __Category_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final String _tmpStyleTag;
            if (_cursor.isNull(_cursorIndexOfStyleTag)) {
              _tmpStyleTag = null;
            } else {
              _tmpStyleTag = _cursor.getString(_cursorIndexOfStyleTag);
            }
            final boolean _tmpIsFavorite;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp != 0;
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            _item = new DesignItem(_tmpId,_tmpTitle,_tmpCategory,_tmpImageUrl,_tmpStyleTag,_tmpIsFavorite,_tmpViewCount);
            _result.add(_item);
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
  public Flow<List<DesignItem>> getByCategory(final Category category) {
    final String _sql = "SELECT * FROM designs WHERE category = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, __Category_enumToString(category));
    return CoroutinesRoom.createFlow(__db, false, new String[] {"designs"}, new Callable<List<DesignItem>>() {
      @Override
      @NonNull
      public List<DesignItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfStyleTag = CursorUtil.getColumnIndexOrThrow(_cursor, "styleTag");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final List<DesignItem> _result = new ArrayList<DesignItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DesignItem _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final Category _tmpCategory;
            _tmpCategory = __Category_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final String _tmpStyleTag;
            if (_cursor.isNull(_cursorIndexOfStyleTag)) {
              _tmpStyleTag = null;
            } else {
              _tmpStyleTag = _cursor.getString(_cursorIndexOfStyleTag);
            }
            final boolean _tmpIsFavorite;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp != 0;
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            _item = new DesignItem(_tmpId,_tmpTitle,_tmpCategory,_tmpImageUrl,_tmpStyleTag,_tmpIsFavorite,_tmpViewCount);
            _result.add(_item);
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
  public Flow<List<DesignItem>> getFavorites() {
    final String _sql = "SELECT * FROM designs WHERE isFavorite = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"designs"}, new Callable<List<DesignItem>>() {
      @Override
      @NonNull
      public List<DesignItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfStyleTag = CursorUtil.getColumnIndexOrThrow(_cursor, "styleTag");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final List<DesignItem> _result = new ArrayList<DesignItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DesignItem _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final Category _tmpCategory;
            _tmpCategory = __Category_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final String _tmpStyleTag;
            if (_cursor.isNull(_cursorIndexOfStyleTag)) {
              _tmpStyleTag = null;
            } else {
              _tmpStyleTag = _cursor.getString(_cursorIndexOfStyleTag);
            }
            final boolean _tmpIsFavorite;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp != 0;
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            _item = new DesignItem(_tmpId,_tmpTitle,_tmpCategory,_tmpImageUrl,_tmpStyleTag,_tmpIsFavorite,_tmpViewCount);
            _result.add(_item);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private String __Category_enumToString(@NonNull final Category _value) {
    switch (_value) {
      case BEDROOM: return "BEDROOM";
      case LIVING_ROOM: return "LIVING_ROOM";
      case KITCHEN: return "KITCHEN";
      case OFFICE: return "OFFICE";
      case DINING: return "DINING";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private Category __Category_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "BEDROOM": return Category.BEDROOM;
      case "LIVING_ROOM": return Category.LIVING_ROOM;
      case "KITCHEN": return Category.KITCHEN;
      case "OFFICE": return Category.OFFICE;
      case "DINING": return Category.DINING;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
