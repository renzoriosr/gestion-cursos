package com.universidad.coursecatalog.infrastructure.config;

import com.universidad.coursecatalog.application.usecase.*;
import com.universidad.coursecatalog.domain.repository.CursoRepository;
import com.universidad.coursecatalog.domain.repository.PeriodoAcademicoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
public class BeanConfiguration {

    @Bean
    public CrearCursoUseCase crearCursoUseCase(CursoRepository cursoRepository) {
        return new CrearCursoUseCase(cursoRepository);
    }

    @Bean
    public AsignarPrerrequisitosUseCase asignarPrerrequisitosUseCase(
            CursoRepository cursoRepository) {
        return new AsignarPrerrequisitosUseCase(cursoRepository);
    }

    @Bean
    public ConsultarVacantesUseCase consultarVacantesUseCase(
            CursoRepository cursoRepository) {
        return new ConsultarVacantesUseCase(cursoRepository);
    }

    @Bean
    public AbrirPeriodoUseCase abrirPeriodoUseCase(
            PeriodoAcademicoRepository periodoRepository) {
        return new AbrirPeriodoUseCase(periodoRepository);
    }
}
