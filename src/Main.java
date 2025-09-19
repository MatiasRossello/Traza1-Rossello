import Entidades.*;
import lombok.*;
import org.example.repositorios.InMemoryRepository;
import Entidades.Empresa; // o el paquete correcto de tu Empresa


import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        // Inicializar repositorios
       InMemoryRepository<Empresa> empresaRepository = new org.example.repositorios.InMemoryRepository<>();

Pais Argentina = Pais.builder()
        .id(1L)
        .nombre("Argentina")
        .build();

Provincia BuenosAires = Provincia.builder()
        .id(1L)
        .nombre("BuenosAires")
        .pais(Argentina)
        .build();

Localidad Caba = Localidad.builder()
        .id(1L)
        .nombre("Caba")
        .provincia(BuenosAires)
        .build();

Domicilio domicilioCB = Domicilio.builder()
        .id(1L)
        .calle("Roque Saenz peña")
        .numero(3524)
        .cp(5509)
        .localidad(Caba)
        .build();

Localidad LaPlata = Localidad.builder()
        .id(2L)
        .nombre("La Plata")
        .provincia(BuenosAires)
        .build();

Domicilio domicilioLP = Domicilio.builder()
        .id(2L)
        .calle("San Martin")
        .numero(3423)
        .cp(5505)
        .localidad(LaPlata)
        .build();

Provincia Cordoba = Provincia.builder()
        .id(2L)
        .nombre("Cordoba")
        .pais(Argentina)
        .build();

Localidad CordobaCapital = Localidad.builder()
        .id(3L)
        .nombre("Cordoba Capital")
        .provincia(Cordoba)
        .build();

Domicilio domicilioCC = Domicilio.builder()
        .id(3L)
        .calle("Chile")
        .numero(3433)
        .cp(5505)
        .localidad(CordobaCapital)
        .build();

Localidad VillaCarlosPaz = Localidad.builder()
        .id(4L)
        .nombre("Villa Carlos Paz")
        .provincia(Cordoba)
        .build();

Domicilio domicilioVCP = Domicilio.builder()
        .id(4L)
        .calle("Alberti")
        .numero(8933)
        .cp(5505)
        .localidad(VillaCarlosPaz)
        .build();

Sucursal sucursal1 = Sucursal.builder()
        .id(1L)
        .nombre("Sucursal1")
        .horarioApertura(LocalTime.of(12,00))
        .horarioCierre(LocalTime.of(18,00))
        .es_Casa_Matriz(false)
        .domicilio(domicilioCB)
        .build();

Sucursal sucursal2 = Sucursal.builder()
        .id(2L)
        .nombre("Sucursal2")
        .horarioApertura(LocalTime.of(12,00))
        .horarioCierre(LocalTime.of(18,00))
        .es_Casa_Matriz(false)
        .domicilio(domicilioLP)
        .build();

Sucursal sucursal3 = Sucursal.builder()
        .id(3L)
        .nombre("Sucursal3")
        .horarioApertura(LocalTime.of(12,00))
        .horarioCierre(LocalTime.of(18,00))
        .es_Casa_Matriz(false)
        .domicilio(domicilioCC)
        .build();

Sucursal sucursal4 = Sucursal.builder()
        .id(4L)
        .nombre("Sucursal4")
        .horarioApertura(LocalTime.of(12,00))
        .horarioCierre(LocalTime.of(18,00))
        .es_Casa_Matriz(false)
        .domicilio(domicilioVCP)
        .build();

Empresa Instecmec = Empresa.builder()
        .id(1L)
        .nombre("Instecmec")
        .razonSocial("S.A")
        .cuit(123123)
        .logo("Instecmec Logo")
        .sucursales(new HashSet<>(Set.of(sucursal1, sucursal2)))
        .build();

Empresa Samaco = Empresa.builder()
        .id(2L)
        .nombre("Samaco")
        .razonSocial("S.A")
        .cuit(123123)
        .logo("Samaco Logo")
        .sucursales(new HashSet<>(Set.of(sucursal3, sucursal4)))
        .build();

sucursal1.setEmpresa(Instecmec);
sucursal2.setEmpresa(Instecmec);
sucursal3.setEmpresa(Samaco);
sucursal4.setEmpresa(Samaco);

empresaRepository.save(Instecmec);
empresaRepository.save(Samaco);

        // Se muestran todas las empresas
        System.out.println("Todas las empresas:");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);

        // Buscamos empresa por ID
        Optional<Empresa> empresaEncontrada = empresaRepository.findById(1L);
        empresaEncontrada.ifPresent(e -> System.out.println("Empresa encontrada por ID 1: " + e));

        // Buscar empresa por nombre
        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println("Empresas con nombre 'Empresa 1':");
        empresasPorNombre.forEach(System.out::println);

        // Actualizar empresa buscando por ID
        Empresa empresaActualizada = Empresa.builder()
                .id(1L)
                .nombre("Empresa 1 Actualizada")
                .razonSocial("Razon Social 1 Actualizada")
                .cuit(243242)
                .sucursales(Instecmec.getSucursales())
                .build();

        empresaRepository.genericUpdate(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(1L);
        empresaVerificada.ifPresent(e -> System.out.println("Empresa después de la actualización: " + e));

        // Eliminar empresa Buscando por ID
        empresaRepository.genericDelete(1L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(1L);
        if (empresaEliminada.isEmpty()) {
            System.out.println("La empresa con ID 1 ha sido eliminada.");
        }

        // Mostrar todas las empresas
        System.out.println("Todas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);
        System.out.println("--------------Mostrar las sucursales de una empresa determinada");
        // Mostrar las sucursales de una empresa
        Optional<Empresa> empresa = empresaRepository.findById(2L);
        if (empresa.isPresent()) {
            System.out.println("Sucursales de la empresa con ID "  + ":");
            Set<Sucursal> sucursales = empresa.get().getSucursales();
            sucursales.forEach(System.out::println);
        } else {
            System.out.println("Empresa con ID " + " no encontrada.");
        }







    }
}