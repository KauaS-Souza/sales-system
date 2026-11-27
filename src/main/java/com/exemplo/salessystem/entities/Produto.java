
package com.exemplo.salessystem.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Produto {

    private long id;
    private String nome;
    private double preco;
    private boolean disponivel;

}
