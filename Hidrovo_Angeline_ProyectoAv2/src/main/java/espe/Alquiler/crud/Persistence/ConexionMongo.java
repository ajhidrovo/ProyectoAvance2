package espe.Alquiler.crud.Persistence;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import espe.Alquiler.crud.model.Alquiler;
import espe.Alquiler.crud.model.Vehiculo;
import org.bson.Document;
public class ConexionMongo {
    private static final String CONNECTION_STRING = "mongodb+srv://devrental_user:DevRental123@cluster0.pa7z229.mongodb.net/?appName=Cluster0";
    private static final String DATABASE_NAME = "devrental_db";
    private static final String COLLECTION_NAME = "alquileres";
    private static MongoClient mongoClient = null;
    private static MongoDatabase database = null;
    private static MongoCollection<Document> collection = null;
    public static boolean conectar() {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DATABASE_NAME);
            collection = database.getCollection(COLLECTION_NAME);

            System.out.println(" Conexión exitosa a MongoDB Atlas");
            return true;
        } catch (Exception e) {
            System.err.println(" Error al conectar a MongoDB: " + e.getMessage());
            return false;
        }
    }

    /**
     * Guarda un alquiler en MongoDB Atlas
     */
    public static boolean guardarAlquiler(Alquiler alquiler) {
        try {
            if (collection == null) {
                if (!conectar()) {
                    return false;
                }
            }

            // Convertir Alquiler a Document (JSON)
            Document docAlquiler = new Document();
            docAlquiler.append("_id", alquiler.getId());
            docAlquiler.append("cliente_nombre", alquiler.getClienteNombre());
            docAlquiler.append("cliente_documento", alquiler.getClienteDocumento());

            // Información del vehículo
            Vehiculo vehiculo = alquiler.getVehiculo();
            Document docVehiculo = new Document();
            docVehiculo.append("placa", vehiculo.getPlaca());
            docVehiculo.append("marca", vehiculo.getMarca());
            docVehiculo.append("modelo", vehiculo.getModelo());
            docVehiculo.append("precio_dia", vehiculo.getPrecioDia());
            docVehiculo.append("tipo", vehiculo.getClass().getSimpleName());

            docAlquiler.append("vehiculo", docVehiculo);
            docAlquiler.append("dias", alquiler.getDias());
            docAlquiler.append("fecha_alquiler", alquiler.getFechaAlquiler().toString());
            docAlquiler.append("costo_total", alquiler.getCostoTotal());
            docAlquiler.append("fecha_registro", new java.util.Date());

            // Insertar documento en MongoDB
            collection.insertOne(docAlquiler);

            System.out.println("Alquiler guardado en MongoDB: " + alquiler.getId());
            return true;

        } catch (Exception e) {
            System.err.println(" Error al guardar en MongoDB: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cierra la conexión
     */
    public static void desconectar() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("Conexión a MongoDB cerrada");
        }
    }
}