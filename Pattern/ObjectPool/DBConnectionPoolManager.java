package Pattern.ObjectPool;

import java.util.ArrayList;
import java.util.List;

public class DBConnectionPoolManager {
    private List<DBConnection> freeConnections = new ArrayList<>();
    private List<DBConnection> connectionInUse = new ArrayList<>();
    private static DBConnectionPoolManager poolManager;
    final int INITIAL_POOL_SIZE = 3;
    final int MAX_POOL_SIZE = 6;
    private DBConnectionPoolManager(){
        for (int i = 0; i < INITIAL_POOL_SIZE; i++){
            freeConnections.add(new DBConnection());
        }
    }
    public static DBConnectionPoolManager getInstance(){
        if(poolManager == null){
            synchronized (DBConnectionPoolManager.class){
                if(poolManager == null){
                    poolManager = new DBConnectionPoolManager();
                }
            }
        }
        return poolManager;
    }
    public synchronized DBConnection getDBConnection(){
        if (freeConnections.isEmpty() && connectionInUse.size() < MAX_POOL_SIZE){
            freeConnections.add(new DBConnection());
        }
        else if(freeConnections.isEmpty() && connectionInUse.size() >= MAX_POOL_SIZE){
            return null;
        }
        DBConnection connection = freeConnections.getLast();
        connectionInUse.add(connection);
        freeConnections.removeLast();
        return connection;
    }
    public synchronized void releaseDBConnection(DBConnection connection){
        connectionInUse.remove(connection);
        freeConnections.add(connection);
    }
}
