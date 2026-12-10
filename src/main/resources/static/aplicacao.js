const seletorCidade = document.getElementById("cidade");
const resultado = document.getElementById("resultado");
const aviso = document.getElementById("aviso");

async function carregarCidades() {
  try {
    const resposta = await fetch("/cidades");
    if (!resposta.ok) throw new Error("Não foi possível carregar os municípios.");
    const cidades = await resposta.json();
    seletorCidade.innerHTML = '<option value="">Escolha um município</option>';
    cidades.forEach(cidade => {
      const opcao = document.createElement("option");
      opcao.value = cidade.id;
      opcao.textContent = cidade.nome;
      seletorCidade.appendChild(opcao);
    });
  } catch (erro) {
    aviso.textContent = erro.message;
  }
}

async function consultarPontos() {
  const cidadeId = seletorCidade.value;
  resultado.innerHTML = "";
  if (!cidadeId) {
    aviso.textContent = "Selecione um município antes de consultar.";
    return;
  }
  try {
    const resposta = await fetch(`/pontos-vacinacao/${cidadeId}`);
    const pontos = await resposta.json();
    if (!resposta.ok) throw new Error(pontos.mensagem || "Falha na consulta.");
    if (pontos.length === 0) {
      aviso.textContent = "Nenhum ponto cadastrado para este município.";
      return;
    }
    aviso.textContent = `${pontos.length} ponto(s) encontrado(s).`;
    pontos.forEach(ponto => {
      const cartao = document.createElement("article");
      cartao.className = "cartao";
      const titulo = document.createElement("h3");
      titulo.textContent = ponto.nome;
      const dados = [
        `Endereço: ${ponto.endereco}`,
        `Telefone: ${ponto.telefone || "Não informado"}`,
        `Horário: ${ponto.horarioAtendimento || "Não informado"}`,
        `Vacinas: ${ponto.vacinas || "Consultar unidade"}`
      ];
      cartao.appendChild(titulo);
      dados.forEach(item => {
        const paragrafo = document.createElement("p");
        paragrafo.textContent = item;
        cartao.appendChild(paragrafo);
      });
      resultado.appendChild(cartao);
    });
  } catch (erro) {
    aviso.textContent = erro.message;
  }
}

document.getElementById("consultar").addEventListener("click", consultarPontos);
carregarCidades();
