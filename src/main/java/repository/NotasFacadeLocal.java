/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;

import Dao.Notas;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author jesus
 */
@Local
public interface NotasFacadeLocal {

    void create(Notas notas);

    void edit(Notas notas);

    void remove(Notas notas);

    Notas find(Object id);

    List<Notas> findAll();

    List<Notas> findRange(int[] range);

    int count();
    
}
