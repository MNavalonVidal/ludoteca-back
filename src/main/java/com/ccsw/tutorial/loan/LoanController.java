package com.ccsw.tutorial.loan;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ccsw.tutorial.loan.model.Loan;
import com.ccsw.tutorial.loan.model.LoanDto;
import com.ccsw.tutorial.loan.model.LoanSearchDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * @author ccsw
 *
 */
@Tag(name = "Loan", description = "API of Loan")
@RestController
@RequestMapping("/loan")
@CrossOrigin(origins = "*")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @Autowired
    private ModelMapper mapper;

    /**
     * Método para recuperar un listado paginado y filtrado de {@link Loan}
     *
     * @param dto dto de búsqueda y paginación
     * @return {@link Page} de {@link LoanDto}
     */
    @Operation(summary = "Find Page", description = "Method that return a filtered page of Loans")
    @PostMapping
    public Page<LoanDto> findPage(@RequestBody LoanSearchDto dto) {

        // Pide la página de préstamos filtrados al servicio
        Page<Loan> page = loanService.findPage(dto);

        // Convierte cada entidad Loan a LoanDto usando ModelMapper
        List<LoanDto> loans = page.getContent().stream().map(loan -> mapper.map(loan, LoanDto.class)).toList();

        // Devuelve una nueva página con los DTOs manteniendo el pageable y el total de elementos
        return new PageImpl<>(
                loans,
                page.getPageable(),
                page.getTotalElements()
        );
    }

    /**
     * Método para crear o actualizar un {@link Loan}
     *
     * @param id PK de la entidad
     * @param dto datos de la entidad
     */
    @Operation(summary = "Save or Update", description = "Method that saves or updates a Loan")
    @PutMapping({"", "/{id}"})
    public void save(@PathVariable(name = "id", required = false) Long id, @RequestBody LoanDto dto) {

        // Guarda el préstamo nuevo si id es null o modifica el existente
        loanService.save(id, dto);
    }

    /**
     * Método para borrar un {@link Loan}
     *
     * @param id PK de la entidad
     */
    @Operation(summary = "Delete", description = "Method that deletes a Loan")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) throws Exception {
        // Elimina el préstamo por su id
        loanService.delete(id);
    }

    // ExceptionHandler captura excepciones IllegalArgumentException
    @ExceptionHandler(IllegalArgumentException.class)
    // Las convierte en HTTP BAD_REQUEST (error 400)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleValidationException(IllegalArgumentException ex) {
        // Y retorna el mensaje de la excepción
        return ex.getMessage();
    }
}
