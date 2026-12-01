package cl.duoc.tallerbicicletas.repository;

import cl.duoc.tallerbicicletas.model.Bicicleta;
import cl.duoc.tallerbicicletas.model.BicicletaElectrica;
import cl.duoc.tallerbicicletas.model.BicicletaMontanya;
import cl.duoc.tallerbicicletas.utils.Conexion;

import java.lang.reflect.Type;
import java.sql.*;
import java.util.ArrayList;

public class BibicletaRepository {
    /* ↓ Inicio de tu código ↓ */
    //resp / buscart =bicicletas burcar1=b

    private Connection coneLocal;

    public boolean agregarBicicleta(Bicicleta b) throws SQLException {
        boolean resp=false;
        try {

            coneLocal=new Conexion().getCone();
            String sql="INSERT INTO bicicleta VALUES(null,?,?,?,?,?,?,?,?)";//SON9 8 mas null
            PreparedStatement ps=coneLocal.prepareStatement(sql);
            ps.setString(1,b.getTipo());
            ps.setString(2,b.getCodigo());
            ps.setInt(3,b.getAnioFabricacion());
            ps.setDouble(4,b.getPeso());

            if (b instanceof BicicletaElectrica e){
                //ps.setString(5,"BicicletaElectrica");
                ps.setInt(5,e.getAutonomiaKm());
                ps.setBoolean(6,e.isBateriaCertificada());
                ps.setBoolean(7,e.tieneGarantiaExtendida());
                ps.setNull(8, Types.INTEGER);
            }else if(b instanceof BicicletaMontanya m){
                ps.setInt(5,m.getSuspensiones());
                ps.setNull(6,Types.INTEGER);
                ps.setNull(7,Types.BOOLEAN);
                ps.setNull(8,Types.BOOLEAN);
            }
            int i= ps.executeUpdate();
            if(i==1){
                resp=true;
            }


        } catch (Exception ex) {
            System.err.println(ex.getMessage());;
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean modificarBicicleta(Bicicleta b) throws SQLException {
        boolean resp=false;
        try {

            coneLocal=new Conexion().getCone();
            String sql="UPDATE bicicleta SET tipo=?,codigo=?,anioFabricacion=?,peso=?,autonomiaKm=?,bateriaCertificada=?,garantiaExtendida=?,suspensiones=? WHERE id=?";//SON9 8 mas null
            PreparedStatement ps=coneLocal.prepareStatement(sql);
            ps.setString(1,b.getTipo());
            ps.setString(2,b.getCodigo());
            ps.setInt(3,b.getAnioFabricacion());
            ps.setDouble(4,b.getPeso());

            if (b instanceof BicicletaElectrica e){
                //ps.setString(5,"BicicletaElectrica");
                ps.setInt(5,e.getAutonomiaKm());
                ps.setBoolean(6,e.isBateriaCertificada());
                ps.setBoolean(7,e.tieneGarantiaExtendida());
                ps.setNull(8, Types.INTEGER);
            }else if(b instanceof BicicletaMontanya m){
                ps.setInt(5,m.getSuspensiones());
                ps.setNull(6,Types.INTEGER);
                ps.setNull(7,Types.BOOLEAN);
                ps.setNull(8,Types.BOOLEAN);
            }
            int i= ps.executeUpdate();
            if(i==1){
                resp=true;
            }


        } catch (Exception ex) {
            System.err.println(ex.getMessage());;
        }finally {
            coneLocal.close();
        }return resp;
    }
    public boolean eliminarBicicleta(int id) throws SQLException {

        boolean resp=false;
        try {
            coneLocal=new Conexion().getCone();
            String sql="DELETE FROM bicicleta WHERE id=?";//SON9 8 mas null
            PreparedStatement ps=coneLocal.prepareStatement(sql);
            ps.setInt(1,id);

            int i= ps.executeUpdate();
            if(i==1){
                resp=true;
            }
        }catch (Exception ex) {
            System.err.println(ex.getMessage());;
        }finally {
            coneLocal.close();
        }
        return resp;
    }
    public ArrayList obtenerBicicletas() throws SQLException {
        ArrayList<Bicicleta> bicicletas = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE * FROM bicicleta";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            Bicicleta b=null;
            while (rs.next()) {

                int id=b.getId();
                String codigo = b.getCodigo();
                String tipo = b.getTipo();
                int anioFabricacion = b.getAnioFabricacion();
                double peso = b.getPeso();

                if (b.getTipo().equals("BicicletaElectrica")) {
                    int autonomiaKm = 1;
                    boolean bateriaCertificada =true;
                    boolean garantiaExtendida =true;
                    b=new BicicletaElectrica(id,codigo,anioFabricacion,peso,autonomiaKm,bateriaCertificada,garantiaExtendida);
                } else if (b.getTipo().equals("BicicletaMontaya")) {
                    int suspensiones=1;
                    b=new BicicletaMontanya(id,codigo,anioFabricacion,peso,suspensiones);
                }
                bicicletas.add(b);
            }
        }catch(Exception ex){
                System.err.println(ex.getMessage());

            }finally{
                coneLocal.close();
            }
            return bicicletas;
        }
    }
    /* ↑ Fin de tu código ↑ */

