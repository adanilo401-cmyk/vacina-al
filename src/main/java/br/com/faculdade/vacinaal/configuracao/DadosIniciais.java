package br.com.faculdade.vacinaal.configuracao;

import br.com.faculdade.vacinaal.modelo.Cidade;
import br.com.faculdade.vacinaal.modelo.PontoVacinacao;
import br.com.faculdade.vacinaal.repositorio.CidadeRepositorio;
import br.com.faculdade.vacinaal.repositorio.PontoVacinacaoRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DadosIniciais {
    @Bean
    CommandLineRunner carregarDados(CidadeRepositorio cidades, PontoVacinacaoRepositorio pontos) {
        return args -> {
            String[] nomes = {
                "Água Branca","Anadia","Arapiraca","Atalaia","Barra de Santo Antônio",
                "Barra de São Miguel","Batalha","Belém","Belo Monte","Boca da Mata",
                "Cacimbinhas","Cajueiro","Campestre","Campo Alegre","Campo Grande",
                "Canapi","Capela"," Carneiros","Chã Preta","Coité do Nóia",
                "Colônia Leopoldina","Coqueiro Seco","Coruripe","Craíbas","Delmiro Gouveia",
                "Dois Riachos","Estrela de Alagoas","Feira Grande","Feliz Deserto","Flexeiras",
                "Girau do Ponciano","Ibateguara","Igaci","Igreja Nova","Inhapi",
                "Jacaré dos Homens","Jacuípe","Japaratinga","Jaramataia","Jequiá da Praia",
                "Joaquim Gomes","Jundiá","Junqueiro","Lagoa da Canoa","Limoeiro de Anadia",
                "Maceió","Major Isidoro","Mar Vermelho","Maragogi","Maravilha",
                "Marechal Deodoro","Maribondo","Mata Grande","Matriz de Camaragibe","Messias",
                "Minador do Negrão","Monteirópolis","Murici","Novo Lino","Olho d'Água das Flores",
                "Olho d'Água do Casado","Olho d'Água Grande","Olivença","Ouro Branco","Palestina",
                "Palmeira dos Índios","Pão de Açúcar","Pariconha","Paripueira","Passo de Camaragibe",
                "Paulo Jacinto","Penedo","Piaçabuçu"," Pilar","Pindoba",
                "Piranhas","Poço das Trincheiras","Porto Calvo","Porto de Pedras","Porto Real do Colégio",
                "Quebrangulo","Rio Largo","Roteiro","Santa Luzia do Norte","Santana do Ipanema",
                "Santana do Mundaú","São Brás","São José da Laje","São José da Tapera","São Luís do Quitunde",
                "São Miguel dos Campos","São Miguel dos Milagres","São Sebastião","Satuba","Senador Rui Palmeira",
                "Tanque d'Arca","Taquarana","Teotônio Vilela","Traipu","União dos Palmares",
                "Viçosa"
            };

            for (String nome : nomes) {
                String nomeLimpo = nome.trim();
                cidades.findByNomeIgnoreCase(nomeLimpo)
                        .orElseGet(() -> cidades.save(new Cidade(nomeLimpo, "AL")));
            }

            // Pontos abaixo são exemplos demonstrativos. Substitua por dados oficiais confirmados.
            Cidade maceio = cidades.findByNomeIgnoreCase("Maceió").orElseThrow();
            Cidade arapiraca = cidades.findByNomeIgnoreCase("Arapiraca").orElseThrow();
            Cidade palmeira = cidades.findByNomeIgnoreCase("Palmeira dos Índios").orElseThrow();

            if (pontos.findByCidadeIdOrderByNomeAsc(maceio.getId()).isEmpty()) {
                pontos.save(new PontoVacinacao("Unidade de Saúde - Exemplo Maceió",
                        "Endereço demonstrativo - substituir por endereço oficial", "(82) 0000-0000",
                        "Consultar horário com a unidade", "Consultar vacinas disponíveis", maceio));
            }
            if (pontos.findByCidadeIdOrderByNomeAsc(arapiraca.getId()).isEmpty()) {
                pontos.save(new PontoVacinacao("Unidade de Saúde - Exemplo Arapiraca",
                        "Endereço demonstrativo - substituir por endereço oficial", "(82) 0000-0000",
                        "Consultar horário com a unidade", "Consultar vacinas disponíveis", arapiraca));
            }
            if (pontos.findByCidadeIdOrderByNomeAsc(palmeira.getId()).isEmpty()) {
                pontos.save(new PontoVacinacao("Unidade de Saúde - Exemplo Palmeira dos Índios",
                        "Endereço demonstrativo - substituir por endereço oficial", "(82) 0000-0000",
                        "Consultar horário com a unidade", "Consultar vacinas disponíveis", palmeira));
            }
        };
    }
}
