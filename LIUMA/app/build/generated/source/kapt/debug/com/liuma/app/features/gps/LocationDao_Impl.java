package com.liuma.app.features.gps;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Integer;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class LocationDao_Impl implements LocationDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<LocationEntity> __insertAdapterOfLocationEntity;

  public LocationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfLocationEntity = new EntityInsertAdapter<LocationEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `locations` (`id`,`lat`,`lng`,`timestamp`,`deviceId`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final LocationEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindDouble(2, entity.getLat());
        statement.bindDouble(3, entity.getLng());
        statement.bindLong(4, entity.getTimestamp());
        if (entity.getDeviceId() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getDeviceId());
        }
      }
    };
  }

  @Override
  public Object insertLocation(final LocationEntity location,
      final Continuation<? super Unit> $completion) {
    if (location == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfLocationEntity.insert(_connection, location);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<LocationEntity>> getAllLocations() {
    final String _sql = "SELECT * FROM locations ORDER BY timestamp ASC";
    return FlowUtil.createFlow(__db, false, new String[] {"locations"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfLat = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lat");
        final int _columnIndexOfLng = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lng");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final int _columnIndexOfDeviceId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "deviceId");
        final List<LocationEntity> _result = new ArrayList<LocationEntity>();
        while (_stmt.step()) {
          final LocationEntity _item;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final double _tmpLat;
          _tmpLat = _stmt.getDouble(_columnIndexOfLat);
          final double _tmpLng;
          _tmpLng = _stmt.getDouble(_columnIndexOfLng);
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          final String _tmpDeviceId;
          if (_stmt.isNull(_columnIndexOfDeviceId)) {
            _tmpDeviceId = null;
          } else {
            _tmpDeviceId = _stmt.getText(_columnIndexOfDeviceId);
          }
          _item = new LocationEntity(_tmpId,_tmpLat,_tmpLng,_tmpTimestamp,_tmpDeviceId);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getAllLocationsSync(final Continuation<? super List<LocationEntity>> $completion) {
    final String _sql = "SELECT * FROM locations ORDER BY timestamp ASC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfLat = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lat");
        final int _columnIndexOfLng = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lng");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final int _columnIndexOfDeviceId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "deviceId");
        final List<LocationEntity> _result = new ArrayList<LocationEntity>();
        while (_stmt.step()) {
          final LocationEntity _item;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final double _tmpLat;
          _tmpLat = _stmt.getDouble(_columnIndexOfLat);
          final double _tmpLng;
          _tmpLng = _stmt.getDouble(_columnIndexOfLng);
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          final String _tmpDeviceId;
          if (_stmt.isNull(_columnIndexOfDeviceId)) {
            _tmpDeviceId = null;
          } else {
            _tmpDeviceId = _stmt.getText(_columnIndexOfDeviceId);
          }
          _item = new LocationEntity(_tmpId,_tmpLat,_tmpLng,_tmpTimestamp,_tmpDeviceId);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteLocations(final List<Integer> ids,
      final Continuation<? super Unit> $completion) {
    final StringBuilder _stringBuilder = new StringBuilder();
    _stringBuilder.append("DELETE FROM locations WHERE id IN (");
    final int _inputSize = ids.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        for (Integer _item : ids) {
          if (_item == null) {
            _stmt.bindNull(_argIndex);
          } else {
            _stmt.bindLong(_argIndex, _item);
          }
          _argIndex++;
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
