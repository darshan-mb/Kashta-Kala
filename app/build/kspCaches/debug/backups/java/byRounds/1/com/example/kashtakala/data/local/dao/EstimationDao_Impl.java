package com.example.kashtakala.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.kashtakala.data.local.entity.EstimationEntity;
import java.lang.Class;
import java.lang.Exception;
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
public final class EstimationDao_Impl implements EstimationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<EstimationEntity> __insertionAdapterOfEstimationEntity;

  public EstimationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfEstimationEntity = new EntityInsertionAdapter<EstimationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `estimations` (`id`,`furnitureType`,`length`,`width`,`height`,`unit`,`woodType`,`surfaceArea`,`volume`,`wastageBuffer`,`totalWood`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EstimationEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getFurnitureType());
        statement.bindDouble(3, entity.getLength());
        statement.bindDouble(4, entity.getWidth());
        statement.bindDouble(5, entity.getHeight());
        statement.bindString(6, entity.getUnit());
        statement.bindString(7, entity.getWoodType());
        statement.bindDouble(8, entity.getSurfaceArea());
        statement.bindDouble(9, entity.getVolume());
        statement.bindDouble(10, entity.getWastageBuffer());
        statement.bindDouble(11, entity.getTotalWood());
        statement.bindLong(12, entity.getCreatedAt());
      }
    };
  }

  @Override
  public Object insert(final EstimationEntity estimation,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfEstimationEntity.insert(estimation);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<EstimationEntity>> getAll() {
    final String _sql = "SELECT * FROM estimations ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"estimations"}, new Callable<List<EstimationEntity>>() {
      @Override
      @NonNull
      public List<EstimationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFurnitureType = CursorUtil.getColumnIndexOrThrow(_cursor, "furnitureType");
          final int _cursorIndexOfLength = CursorUtil.getColumnIndexOrThrow(_cursor, "length");
          final int _cursorIndexOfWidth = CursorUtil.getColumnIndexOrThrow(_cursor, "width");
          final int _cursorIndexOfHeight = CursorUtil.getColumnIndexOrThrow(_cursor, "height");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfWoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "woodType");
          final int _cursorIndexOfSurfaceArea = CursorUtil.getColumnIndexOrThrow(_cursor, "surfaceArea");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfWastageBuffer = CursorUtil.getColumnIndexOrThrow(_cursor, "wastageBuffer");
          final int _cursorIndexOfTotalWood = CursorUtil.getColumnIndexOrThrow(_cursor, "totalWood");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<EstimationEntity> _result = new ArrayList<EstimationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EstimationEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpFurnitureType;
            _tmpFurnitureType = _cursor.getString(_cursorIndexOfFurnitureType);
            final double _tmpLength;
            _tmpLength = _cursor.getDouble(_cursorIndexOfLength);
            final double _tmpWidth;
            _tmpWidth = _cursor.getDouble(_cursorIndexOfWidth);
            final double _tmpHeight;
            _tmpHeight = _cursor.getDouble(_cursorIndexOfHeight);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final String _tmpWoodType;
            _tmpWoodType = _cursor.getString(_cursorIndexOfWoodType);
            final double _tmpSurfaceArea;
            _tmpSurfaceArea = _cursor.getDouble(_cursorIndexOfSurfaceArea);
            final double _tmpVolume;
            _tmpVolume = _cursor.getDouble(_cursorIndexOfVolume);
            final double _tmpWastageBuffer;
            _tmpWastageBuffer = _cursor.getDouble(_cursorIndexOfWastageBuffer);
            final double _tmpTotalWood;
            _tmpTotalWood = _cursor.getDouble(_cursorIndexOfTotalWood);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new EstimationEntity(_tmpId,_tmpFurnitureType,_tmpLength,_tmpWidth,_tmpHeight,_tmpUnit,_tmpWoodType,_tmpSurfaceArea,_tmpVolume,_tmpWastageBuffer,_tmpTotalWood,_tmpCreatedAt);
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
}
