package com.example.kashtakala.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.kashtakala.data.local.entity.PortfolioItem;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class PortfolioDao_Impl implements PortfolioDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PortfolioItem> __insertionAdapterOfPortfolioItem;

  private final SharedSQLiteStatement __preparedStmtOfIncrementViewCount;

  public PortfolioDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPortfolioItem = new EntityInsertionAdapter<PortfolioItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `portfolio` (`id`,`title`,`beforePhotoPath`,`afterPhotoPath`,`materialUsed`,`completionDays`,`costRange`,`caption`,`testimonial`,`viewCount`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PortfolioItem entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        if (entity.getBeforePhotoPath() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getBeforePhotoPath());
        }
        statement.bindString(4, entity.getAfterPhotoPath());
        statement.bindString(5, entity.getMaterialUsed());
        statement.bindLong(6, entity.getCompletionDays());
        statement.bindString(7, entity.getCostRange());
        statement.bindString(8, entity.getCaption());
        if (entity.getTestimonial() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getTestimonial());
        }
        statement.bindLong(10, entity.getViewCount());
        statement.bindLong(11, entity.getCreatedAt());
      }
    };
    this.__preparedStmtOfIncrementViewCount = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE portfolio SET viewCount = viewCount + 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final PortfolioItem item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPortfolioItem.insert(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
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
  public Flow<List<PortfolioItem>> getAll() {
    final String _sql = "SELECT * FROM portfolio ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"portfolio"}, new Callable<List<PortfolioItem>>() {
      @Override
      @NonNull
      public List<PortfolioItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfBeforePhotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "beforePhotoPath");
          final int _cursorIndexOfAfterPhotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "afterPhotoPath");
          final int _cursorIndexOfMaterialUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "materialUsed");
          final int _cursorIndexOfCompletionDays = CursorUtil.getColumnIndexOrThrow(_cursor, "completionDays");
          final int _cursorIndexOfCostRange = CursorUtil.getColumnIndexOrThrow(_cursor, "costRange");
          final int _cursorIndexOfCaption = CursorUtil.getColumnIndexOrThrow(_cursor, "caption");
          final int _cursorIndexOfTestimonial = CursorUtil.getColumnIndexOrThrow(_cursor, "testimonial");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<PortfolioItem> _result = new ArrayList<PortfolioItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PortfolioItem _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpBeforePhotoPath;
            if (_cursor.isNull(_cursorIndexOfBeforePhotoPath)) {
              _tmpBeforePhotoPath = null;
            } else {
              _tmpBeforePhotoPath = _cursor.getString(_cursorIndexOfBeforePhotoPath);
            }
            final String _tmpAfterPhotoPath;
            _tmpAfterPhotoPath = _cursor.getString(_cursorIndexOfAfterPhotoPath);
            final String _tmpMaterialUsed;
            _tmpMaterialUsed = _cursor.getString(_cursorIndexOfMaterialUsed);
            final int _tmpCompletionDays;
            _tmpCompletionDays = _cursor.getInt(_cursorIndexOfCompletionDays);
            final String _tmpCostRange;
            _tmpCostRange = _cursor.getString(_cursorIndexOfCostRange);
            final String _tmpCaption;
            _tmpCaption = _cursor.getString(_cursorIndexOfCaption);
            final String _tmpTestimonial;
            if (_cursor.isNull(_cursorIndexOfTestimonial)) {
              _tmpTestimonial = null;
            } else {
              _tmpTestimonial = _cursor.getString(_cursorIndexOfTestimonial);
            }
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new PortfolioItem(_tmpId,_tmpTitle,_tmpBeforePhotoPath,_tmpAfterPhotoPath,_tmpMaterialUsed,_tmpCompletionDays,_tmpCostRange,_tmpCaption,_tmpTestimonial,_tmpViewCount,_tmpCreatedAt);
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
  public Object getCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM portfolio";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
