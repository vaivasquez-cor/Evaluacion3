package cl.duoc.tallerbicicletas.repository;

import cl.duoc.tallerbicicletas.model.Bicicleta;
import cl.duoc.tallerbicicletas.model.BicicletaElectrica;
import cl.duoc.tallerbicicletas.model.BicicletaMontanya;
import cl.duoc.tallerbicicletas.utils.Conexion;

import java.lang.reflect.Type;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class BibicletaRepository {
    /* ↓ Inicio de tu código ↓ */
    //resp / buscart =bicicletas burcar1=b

    private Connection coneLocal;

    public boolean agregarBicicleta(Bicicleta b) throws SQLException {
        boolean resp=false;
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

        return resp;
    }
    /* ↑ Fin de tu código ↑ */
}
