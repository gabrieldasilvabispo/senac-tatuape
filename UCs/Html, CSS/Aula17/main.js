 
/**
 * Gerador de banners e produtos
 */
 
// Gerador de banner com 6 paletas e estilos visuais distintos
 
function gerarBannerSVG(titulo, subtitulo, index) {
    const paletaBanner = [
        ['#0f2027', '#203a43', '#2c5364'], // 1. dark cyan e navy
        ['#833ab4', '#fd1d1d', '#fcb845'], // 2. sunset orange e violet
        ['#11998e', '#38ef7d', '#0575e6'], // 3. Tropical blue
        ['#d31027', '#ea384d', '#7b4397'], // 4. red & purple
        ['#000428', '#004e92', '#00c6ff'], // 5. deep royal blue
        ['#4568dc', '#b06ab3', '#e84393'], // 6.
    ];
    const cores = paletaBanner[index % paletaBanner.length];
 
    //Criando uma string com mutiplas linhas
    //SVG = É uma linguagem que descreve graficos vetoriais bidimensionais
    //Cria imagens escalaveis, isto é que não perdem  a qualidades ao serem
    //redimensionadas, ao contrario das imagens JPEG ou PNG
    const svg = `
   <svg xmlns="http://www.w3.org/2000/svg" width="1200" height="400" viewBox="0 0 1200 400">
   <defs>
        <linearGradient id="bannerGrad-${index}" x1="0%" y1="0%" x2="100%" y2="100%" >
        <stop offset="0%" stop-color="${cores[0]}"/>
        <stop offset="50%" stop-color="${cores[1]}"/>
        <stop offset="100%" stop-color="${cores[2]}"/>
        </linearGradient>
        <pattern id="pat-${index}" width="40" height="40" patternUnits="userSpaceOnUse">
            <circle cx="20" cy="20" r="2" fill="white" opacity="0.15"/>
            </pattern>
        </defs>
        <rect width="100%" height="100%" fill="url(#bannerGrad-${index})"/>
        <rect width="100%" height="100%" fill="url(#pat-${index})"/>
         <circle cx="1100" cy="80" r="180" fill="white" opacity="0.05"/>
          <circle cx="1100" cy="320" r="140" fill="white" opacity="0.05"/>
          </svg>`;
          return `data:image/svg+xml;charset=utf-8,${encodeURIComponent(svg)}`;
}
 
//até aqui criamos um código que cria de forma dinâmica um
// Banner SVG (imagem de fundo vetorial)
//Gerando um fundo sem precisar usar imagens prontas, tudo desenhado pelo código
//width="1200" height="400" define as dimensões do banner no formato horizontal
//A seção <defs> funciona como uma área de configurações
//podendo ser reutilizada a qualquer momento
//Neste código criamos cor gradiente e um padrão de bolinhas
//O banner será formado por 4 camadas
//Camada 1 = Gradiente colorido
//Camada 2 = Textura de bolinhas
//Camada 3 = Grande círculo translúcido à direita
//Camada 4 = Grande círculo translúcido à esquerda
//Gerando um banner responsivo.
 
//Gerador de Fotos de Produtos
 
function gerarImagemSVG(nomeProduto, categoria, id) {
    const paletas = {
        feminina: ['#e84393', '#fd79a8', '#6c5ce7', '#d63031'] ,
        masculina: ['#0984e3', '#74b9ff', '#2d3436', '#00cec9'],
        infantil: ['#00b894', '#55efc4', '#fdcb6e', '#e17055']
    };
    //Escolha da paleta
    const cores = paletas[categoria] || ['#6c5ce7', '#a29bfe'];
    const cor1 = cores[id % cores.length];
    //cores é un array
    const cor2 = cores[(id + 1)% cores.length];
    //id + 1) % cores.length - soma 1 ao indice e pega a proxima coe
   let icone = '';  //criando uma variavel vazia
    if (categoria === 'feminina') {
        icone = `<path d="M65,40 L95,40 L105,70 L90,70 L115,150 L45,150 L70,70 L55,70 Z" fill="none" stroke="white" stroke-width="4" stroke-linecap="round" stroke-linejoin="round"/>`;
    } else if (categoria === 'masculina') {
        icone = `<path d="M50,40 L70,55 L80,40 L100,40 L110,55 L130,40 L140,80 L125,85 L125,150 L55,150 L55,85 L40,80 Z" fill="none" stroke="white" stroke-width="4" stroke-linecap="round" stroke-linejoin="round"/>`;
    } else {
        icone = `<path d="M55,45 L75,55 L105,55 L125,45 L135,75 L120,80 L120,150 L60,150 L60,80 L45,75 Z" fill="none" stroke="white" stroke-width="4" stroke-linecap="round" stroke-linejoin="round"/>
                <circle cx="90" cy="100" r="10" fill="white" opacity="0.8"/>`;
    }
 
    const svg = `<svg xmlns="http://www.w3.org/2000/svg" width="300" height="320" viewBox="0 0 180 190">
        <defs>
            <linearGradient id="grad-${id}" x1="0%" y1="0%" x2="100%" y2="100%">
                <stop offset="0%" stop-color="${cor1}" />
                <stop offset="100%" stop-color="${cor2}" />
            </linearGradient>
        </defs>
        <rect width="100%" height="100%" fill="url(#grad-${id})"/>
        <g transform="translate(0, 0)">
            ${icone}
        </g>
        <text x="90" y="175" font-family="'Segoe UI', sans-serif" font-size="10" font-weight="bold" fill="white" text-anchor="middle" opacity="0.95">${nomeProduto}</text>
    </svg>`;
 
    return `data:image/svg+xml;charset=utf-8,${encodeURIComponent(svg)}`;
}
/* DADOS DO CARROSEL DE 6 BANNERS */
const BANNERS_DATA = [
    {
        titulo: "Coleção Exclusiva 2026",
        subtitulo: "Descubra as principais tendências da moda com frete grátis para todo Brasil.",
        link: "feminina.html",
        textoBtn: "Ver moda Feminina",
        imagem: "img/banner1.png"
    },
    {
        titulo: "Moda Masculina Urban",
        subtitulo: "Estilo, conforto e elegância em cortes modernos para seu dia a dia.",
        link: "Masculina.html",
        textoBtn: "Ver moda Masculina",
        imagem: "img/banner2.png"
    },
    {
         titulo: "Moda Infantil e Kids",
        subtitulo: "Roupas divertidas e super confortaveis e resistentes para a criançada.",
        link: "Infantil.html",
        textoBtn: "Ver moda Infantil",
        imagem: "img/banner3.png"
    },
    {
         titulo: "Mega Ofertas da Estação",
        subtitulo: "Aproveite descontos imperdiveis de até 40%OFF em itens selecionados.",
        link: "feminina.html",
        textoBtn: "Aproveitar Ofertas",
        imagem: "img/banner4.png"
    },
    {
         titulo: "Lança,emtos de verão",
        subtitulo: "Peças exclusivas e tecidos leves recém-chegados em nosso estoque.",
        link: "masculina.html",
        textoBtn: "Conferir Lançamentos",
        imagem: "img/banner5.png"
    },
    {
         titulo: "Elegancia & Alfaiataria",
        subtitulo: "Blazers, saias e ternos sob medida para ocasiões especiais e trabalho.",
        link: "feminina.html",
        textoBtn: "Ver Coleção Festas",
        imagem: "img/banner6.png"
    }
];
 
let slideAtual = 0;
let intervaloCarrossel = null;
 
function iniciarCarrosselBanners(){
    const wrapper = document.getElementById("carrossel-slides");
    const indicadores = document.getElementById("carrossel-indicadores");
//procurar no HTML um elemento id
// O mesmo se repete no id "carrossel-indicadores"
if(!wrapper || !indicadores) return;
// Vai verificar se um ou dois elementos não foram encontrados
 
//Renderizar os 6 slides
wrapper.innerHTML = BANNERS_DATA.map ((b,i) => `<div class="carrossel-slide">
    <img src="${b.imagem}" alt="${b.titulo}" onerror="this.onerror=null; this.src=gerarBannerSVG(encodeURIComponent('${b.titulo}'), encodeURIComponent('${b.subtitulo}'), ${i});">
    <div class="carrossel-overlay">
    <h2>${b.titulo}</h2>
    <p>${b.subtitulo}</p>
    <a href="${b.link}" class="btn-banner">${b.textoBtn}</a>
    </div>
</div>
`).join ('');
    /*
    Percorrer todos os itens do array BANNERS_DATA e cria o HTML de cada Banner
    .b = banner atual
    .i = posição do banner
    depois o HTML é colocado dentro do wrapper onde cria a estrutura do carrossel
    <img src = ${b.imagem} = define a imagem do banner */
 
     indicadores.innerHTML = BANNERS_DATA.map ((_, i) => `
        <span class="dot ${i===0 ? 'active' : ''}" onclick="irParaSlide(${i})"></span>
        `).join('');
 
        iniciarCarrosselAuto();
}
 
function atualizarPosicaoCarrossel(){
    const wrapper = document.getElementById("carrossel-slides");
    const dots = document.querySelectorAll(".carrossel-indicadores .dot");
    if (!wrapper) return;
 
    wrapper.style.transform = `translateX(-${slideAtual * 100}%)`;
 
    dots.forEach((dot, index) => { //comando para percorrer todas as imagens do carrosel
        if(index===slideAtual){ //imagem atual
            dot.classList.add("active"); //avalia se é o pontinho do slide clicado
        } else {
            dot.classList.remove("active");//se não for, ele volta para imagem principal
 
        }
    });
}
 
    function mudarSlide(direcao) {
        slideAtual += direcao;
        if (slideAtual >= BANNERS_DATA.length) {
            slideAtual = 0;
        } else if (slideAtual < 0) {
            slideAtual = BANNERS_DATA.length - 1;
        }
        atualizarPosicaoCarrossel();
    }
 
    function irParaSlide(index) {
        slideAtual=index;
        atualizarPosicaoCarrossel();
    }
 
    function iniciarCarrosselAuto() {
        pausarCarrossel();
        intervaloCarrossel = setInterval (() => {
            mudarSlide(1);
        }, 4500); // troca de slides a cada 4.5 segundos
    }
 
    function pausarCarrossel() {
        if (intervaloCarrossel){
            clearInterval(intervaloCarrossel)
            intervaloCarrossel = null;
        }
    }
 
    // Gerador da imagens - catalogo completo de produtos
    // Gerar 60  imagens - 20 por categoria
 
    function gerarProdutos(){
        const lista = [];
 
        //20 produtos femininos
        const nomesFem = [
        "Vestido Midi Floral", "Blazer Alfaiataria", "Saia Plissada Premium", "Blusa de Seda Elegant",  
        "Jaqueta de Couro Urban", "Calça Wide Leg", "Top Cropped Satin", "Cardigan de Tricô",  
        "Macacão Verão", "Trench Coat Classic", "Camisa Social Linho", "Vestido Longo Festas",  
        "Short Alfaiataria", "Kimono Estampado", "Blusa Gola Alta", "Saia Jeans Midi",  
        "Casaco Sobretudo", "Body Elegance", "Regata BÁSICA Cotton", "Blazer Oversized Chic"
        ];
        nomesFem.forEach((nome, i) => {
            const id = 100 + i;
            lista.push({
                id: id,
                nome: nome,
                categoria: "feminina",
                preco: parseFloat((89.90 + i * 12.50).toFixed(2)),
                imagem: gerarImagemSVG(nome, "feminina", id)
            });
        });
       
        // 20 produtos masculinos
        const nomesMasc = [
        "Camisa Polo Cotton", "Jaqueta Jeans Classic", "Calça Chino Slim", "Camiseta Oversized Street",  
        "Terno Slim Fit", "Bermuda em Sarja", "Moletom Urban", "Jaqueta Bomber",
        "Camisa Linho Casual", "Regata DryFit Sports", "Calça Cargo Tech", "Sobretudo Wool Premium",
        "Camisa Xadrez Flanela", "Colete Puffer", "Polo Pima Executive", "Calça Jogger Street",
        "Camiseta Gola O", "Jaqueta Motoqueira", "Short D'Água Estampado", "Suéter Gola V"
        ];
        nomesMasc.forEach((nome, i) => {
            const id = 200 + i;
            lista.push({
                id: id,
                nome: nome,
                categoria: "masculina",
                preco: parseFloat((79.90 + i * 14.00).toFixed(2)),
                imagem: gerarImagemSVG(nome, "masculina", id)
            });
        });
 
        // 20 produtos infantil
        const nomesInf = [
        "Conjunto Moletom Kids", "Vestido Infantil Tule", "Camiseta Divertida", "Macacão Bebê Cotton",  
        "Jaqueta Puffer Kids", "Calça Jeans Junior", "Conjunto Verão Praia", "Pijama Estampado Glow",  
        "Salopete Infantil", "Bermuda Tactel Fun", "Casaco com Capuz", "Vestido Floral Little",  
        "Body Bebê Algodão", "Camisa Polo Kids", "Jardineira Jeans", "Conjunto Esportivo Junior",  
        "Regata Estampada", "Cardigan Kids Tricô", "Calça Legging Kids", "Sobretudo Infantil Classic"
        ];
         nomesInf.forEach((nome, i) => {
            const id = 300 + i;
            lista.push({
                id: id,
                nome: nome,
                categoria: "infantil",
                preco: parseFloat((49.90 + i * 10.00).toFixed(2)),
                imagem: gerarImagemSVG(nome, "infantil", id)
            });
        });
       
        return lista;
    }
 
    const PRODUTOS = gerarProdutos();
 
function renderizarDestaques(){
    const grid = document.getElementById("grid-destaques");
 
    if (!grid) return;
 
    const destaques = [...PRODUTOS]
    .sort(() => Math.random() - 0.5)
    .slice(0,20);
 
    grid.innerHTML = destaques.map(produto => `
    <div class="produto-card">
        <img src="${produto.imagem}" alt="${produto.nome}">
        <h3>${produto.nome}</h3>
        <p>${produto.categoria}</p>
        <p class="preco">
            R$ ${produto.preco.toFixed(2)}
        </p>
        <button onclick="alert('Produto ${produto.id} adicionado ao carrrinho')">
            Comprar
            </button>
            </div>
            `).join('');
}
 
document.addEventListener("DOMContentLoaded", () => {
    renderizarDestaques();
});
 

/* Persitência no LocalStorage */
let carrinho = JSON.parse(localStorage.getItem("carrinho_store")) || [];
let pedidosRegistrados = JSON.parse(localStorage.getItem("pedidos_store")) || [
    {
        id: 1001,
        cliente: "Maria Silva",
        email: "maria@email.com",
        data: "2026-11-01",
        total: 189.90,
        status: "Em trasnporte",
        itens: "Vestido Midi Floral (1x)"
    },
    {
      id: 1002,
      cliente: "João Souza",
      email: "joao@email.com",
      data: "2026-11-02",
      total: 249.90,
      status: "Aprovado",
      itens: "Camisa Polo Cottom (2x)"  
    }
];

function salvarDadosLocal(){
    localStorage.setItem("carrinho_store", JSON.stringify(carrinho));// essa linha salva o conteudo da variavel carrinho no armazenamento
                                                                     //local do navegador, convertendo para texto
    localStorage.setItem("pedidos_store", JSON.stringify(pedidosRegistrados));// pedidosRegistrados, contem os dados pedidos (Array ou objeto)
                                                                             //JSON.stringify, transforma os dados (Array ou Objeto) em texto
                                                                             //localStorage.setItem, salva esse texto no armazenamento do navegador
                                                                             //pedido_store, é a chave para identificar os dados armazenados
atualizarContadorCarrinho();
}

function atualizarContadorCarrinho (){
    const countEl =  document.getElementById("carrinho-qtd");
    if (countEl) {
        const totalItens = carrinho.reduce((acc, item) => acc + item.qtd, 0);
        countEl.innerText=totalItens;
    }
    /*
    if (countEl), verificar se o elemento countEl existe, para executar o que estiver dentro das chaves {}
    carrinho.reduce, percorrer todos itens do carrinho para calcular o total da compra
    acc, acumulador, guarda a soma parcial das quantidades
    item, representa cada produto do carrinho durante a passagem pelo Array
    acc + item.qtd, somar a qtd do item atual ao total acumulado 
    0, valor inicial do acumulador, ou seja, começa com 0 itens
    const totalItens, recebe o resultado final da soma de todos os itens
    countEl.innerText = totalItens, exibir o total de itens no carrinho de compras*/ 
}

/* Renderizar a vitrine de Produtos */
function renderizarDestaques(){
    const container = document.getElementById("grid-destaques");
    if (!container) return;
    /*
    function renderizarDestaques(){}, criamos uma função
    const container = document.getElementById("grid-destaques"); = procura no HTML um elemento que possui o id "grid-destaques" e armazena na variavel container
    if (!container) return; = Verifica se o elemento foi encontrado o operador ! significa "não", se container for null, a condição sera verdadeira
    return, interrompe imediatamente a execução da função*/
    
    
    const destaques = [
        PRODUTOS[0],PRODUTOS[1],
        PRODUTOS[20],PRODUTOS[21],
        PRODUTOS[40],PRODUTOS[41],
        PRODUTOS[5],PRODUTOS[25],
    ];   
    /*
    const destaques Foi criado uma constante chamada destaques
    [] indicam que destques é um Array
     PRODUTOS é o Array que contém todos os produtos cadastrados
     cada expressão como PRODUTOS[0] ou PRODUTOS[20], acessa um item especifico desse Array
     Neste treho, estão sendo selecionados os produtos das posições: 0, 1, 20, 21, 40, 41, 5 e 25  */ 

container.innerHTML=montarHTMLProdutos(destaques);
atualizarContadorCarrinho();    
                           

}

function renderizarCategoria(categoria, idContainer){
    const container = document.getElementById(idContainer);
    if (!container) return;

    const filtrados = PRODUTOS.filter(p => p.categoria === categoria);
    container.innerHTML = montarHTMLProdutos(filtrados);
    atualizarContadorCarrinho();
    /* 
    function renderizarCategoria(categoria, idContainer)
    Criamos uma função que recebe dois parâmetros: categoria, idContainer
    
    const container = document.getElementById(idContainer);
    Procura na página o elemento id que foi recebido como parâmetro

     if (!container) return; Verifica se o elemento foi encontrado.
     Se não existir, encerra a função

    const filtrados = PRODUTOS.filter, Cria um novo Array contendo apenas
    os produtos que pertecem a categoria informada

    (p => p.categoria === categoria); Verifica se a sua propriedade categoria é igual ao valor passado para a função

    container.innerHTML = montarHTMLProdutos(filtrados); Gera o HTML dos produtos filtrados e insere o conteudo dentro deste HTML

    atualizarContadorCarrinho(); Atualiza a exibição da quantidade de itens no carrinho*/
}

function montarHTMLProdutos(lista){
    return lista.map(p => `
        <div class="card-produto">
            <img src="${p.imagem}" alt="${p.nome}">
            <div class="card-info">
                <h3>${p.nome}</h3>
            <div class="preco">R$ ${p.preco.toFixed(2)}</div>
                <button class="btn-primary btn-block" onclick="adicionarAoCarrinho(${p.id})">
                Adicionar ao Carrinho
                </button>
            </div>
        </div>

        `).join('');
        /*
        function montarHTMLProdutos(lista) = Cria uma função que recebe uma lista de produtos

        return devolve o resultado gerado pela função

        lista.map(...), percorre todos os produtos da lista criando um bloco HTML para cada um deles

        p => representa cada produto da lista durante a execução do map

        ``(crase) permite criar um texto grande e inserir valores das variaveis usando ${...}

        Gerar o HTML
        ${p.imagem}: insere o caminho da imagem do produto
        ${p.nome}: insere o nome do produto
        ${p.preco.toFixed}: mostra o preço do produto com duas casas decimais
        exemplo: 49.9 vira 49.99
        ${p.id}: insere o id do produto


        no Botão
        onclick="adicionarAoCarrinho(${p.id})">: Significa que , ao clicar no botão, será executado essa função que passa o id daquele produto

        .join(''): unir todos os blocos de HTML */
}

    /* Carrinho de Compras e Checkout */

function adicionarAoCarrinho(idProduto){
    const produto = PRODUTOS.find(p => p.id === idProduto);
    const itemNoCarrinho = carrinho.find(i => i.id === idProduto);
    /* 
    function adicionarAoCarrinho(idProduto): Cria a função que vai receber o id do produto, e será adicionado ao carrinho de compras

    const produto = PRODUTOS.find(...): procura no Array PRODUTOS o produto onde o id é igual ao valor recebido em idProduto

    p => p.id === idProduto: Verifica produto por produto e se o id é igual ao id informado
    find(), retorna ao primeiro produto encontrado. Se não encontrar nenhum, retornar undefined*/

    if (itemNoCarrinho){
        itemNoCarrinho.qtd += 1;
    } else {
        carrinho.push({id: produto.id, nome: produto.nome, preco: produto.preco, qtd: 1});
    }

    salvarDadosLocal();
    alert(`"${produto.nome}" foi adicionado ao carrinho`);
    /*
    if (itemNoCarrinho){: Verifica se o produto ja existe no carrinho

    itemNoCarrinho.qtd += 1;: Se o produto ja estiver no carrinho, sua quantidade é aumentada em 1

    else: executa quando o produto não esta no carrinho
    carrinho.push(...)
    adicionar um novo item ao Array do carrinho
    adicionando o id, nome, preço e a qtd=1

    salvarDadosLocal: Chama a função para salvar os dados atualizados do carrinho

    alert(...): Exibi uma janela de aviso
    ´$(produto.nome)´, inserir o nome do produto escolhido na mensagem
    EX. "camisa" foi adicionado ao carrinho */

}

function abrirModalCarrinho(){
    renderizarItensModal();
    document.getElementById("modal-carrinho").style.display = "flex";
}

function fecharModalCarrinho(){
    document.getElementById("modal-carrinho").style.display = "none";
}

/*
Estamos criando as funções responsaveis abrir e fechar a janela (modal) do carrinho

renderizarItensModal: ele vai atualizar os itens atuais do carrinho
document.getElementById("modal-carrinho").style.display = "none";: ele procura o elemento para adicionar ao carrinho
.style.display = "flex": faz com que o carrinho fique visivel na tela 

function fecharModalCarrinho(): cria a função para fechar a janela do carrinho

.styel.display = "none": faz com que o carrinho desapareça da tela */

function renderizarItensModal(){
    /*Função responsavel por atualizar a exibição do carrinho*/
    const container = document.getElementById("carrinho-itens");
    /* Procuro no HTML um elemento com id carrinho-itens
    Esse elemento será usado para mostrar a lista de produtos no carrinho
    O resultado é armazenado na variável container*/
    const totalEl = document.getElementById("carrinho-total");
    /*Procura o elemento com id carrinho-total, exibindo o valor da compra
    O elemento é guardado na variavel totalEl*/

    if (carrinho.length === 0){
        /* Verifica se o carrinho está vazio
        length representa a qtd de elemento desse Array
        Se for igual a 0, carrinho esta vazio*/
        container.innerHTML = "<p> Seu carrinho está vazio.<p>";
        /* Se o carrinho estiver vazio, exibira a mensagem: "Seu carrinho esta vazio"
        innerHTML permite inserir HTML dentro do elemento*/
        totalEl.innerHTML="0.00";
        /* Define valor 0 no carrinho, fazendo o toal parecer 0 enquanto
        não há itens adicionados no carrinho */
        return;
        /*Encerra a execução da função, como o carrinho está vazio,
        não faz sentido continuar processando valores vazios*/
    }

    container.innerHTML = carrinho.map(item =>`
        <div> class="carrinho-item">
            <div>
                <strong>${item.nome}</strong><br>
                <small>Qtd: ${item.qtd} x R$ ${item.preco.toFixed(2)}</small>
            </div>
            <div>
                <strong>R$ ${(item.preco * item.qtd).toFixed(2)}</strong>
                <button onclick="removerDoCarrinho(${item.id})" style=backgroud:none; border: none; color: red; cursor:pointer; margin-left: 10px;">x</button>
              </div>
         </div>       
        `).join('');
        /*
        O metodo .map percorre todos os elementos do Array
        adicionando cada item escolido 
        as crases `` permite criar textos com multiplas linhas de variaveis
        usando ${}
        cada div representa uma linha do carrinho */

        const total = carrinho.reduce((acc, i) => acc + (i.preco * i.qtd), 0);
        /*O reduce() percorre todos os elementos do Array e acumula o resultado
        acc = acumulador que guarda a soma até o momento
        i = item atual do carrinho*/
        total.innerHTML=total.toFixed(2);
    }

    // Função para remover um produto do carrinho, salvar a alteração feita
    function removerDoCarrinho(idProduto){
        carrinho = carrinho.filter(item => item.id !== idProduto);
        /*filter é um metodo que percorre o Array e mantem os elementos escolidos
        neste caso: Manter os itens onde o ID seja diferente do ID que será removido*/
        salvarDadosLocal();
        renderizarItensModal();
    }

    /* Criando a função para finalizar a compra, que sera executada quando o cliente clicar em "Finaliza Compra"*/  
    function finalizarCompra() {
        if (carrinho.length === 0) return alert("Seu carrinho está vazio");

        const usuarioLogado = JSON.parse(localStorage.getItem("usuario_logado"));
        /* Ele vai ler o nome do usuario e email para realizar o login */

        if(!usuarioLogado) {
            alert("Por Favor, faça login na Àrea do Cliente para concluir a compra.");
            fecharModalCarrinho();
            window.location.href = "cliente.html";
            return;
        }

        const totalCalculado = carrinho.reduce((acc, i) => acc +(i.preco * i.qtd), 0);
        const novoPedido = {
            id: 1000 + pedidosRegistrados.length + 1,
            cliente: usuarioLogado.nome,
            email: usuarioLogado.email,
            data: new Date().toISOString().split('T')(0),/* Cria um objeto com a data e hora atual
            .toISOString() converte a data para formato ISO 8601
            'T' separa a data da hora*/
            total: totalCalculado,
            status: "Aprovado",
            itens: carrinho.map(i => `${i.nome} (${i.qtd}x)`).join(',')
            /* Esse trecho criar uma String com todos os produtos do carrinho
            com, nome e a quantidade de cada item adicionado
            o metodo join, unir todos os elementos do Array numa unica string*/
            
        };

        pedidosRegistrados.push(novoPedido);
        carrinho = [];
        salvarDadosLocal();
        fecharModalCarrinho();

        alert(`Compra realizada com sucesso Nº do pedido: #${novoPedido.id}`);
        window.location.href = "cliente.html";
    }

    /* Area do Cliente */
    /* Simulação do login do cliente */

    function realizarLoginCliente(event){
        /* O parametro event faz o envio do formulario, neste caso
        o formulario de acesso a pagina do cliente */
        event.preventDefault(); 
        /*O formulario não será carregado, somente após a leitura
        dos dados do login*/
        const email = document.getElementById("cliente-email").value;
        /* Procurar o campo email para validar ele */

        const usuario = {
            nome: email.split('@')[0],
            email:email 
            /* primeiro vai ler os caracteres antes do @
            ele vai os caracteres apos o @
            ele vai interpertrar que o nome antes do @
            é o noem do usuario para login */

        };

        /* Salvar os dados do usuario que acabou de realizar o login*/
        localStorage.setItem("usuario_logado", JSON.stringify(usuario));
        /* Converte o objeto usuario em texto*/
        verificarSessaoCliente();

    }

    function verificarSessaoCliente(){      
        const usuario = JSON.parse(localStorage.getItem("ususario_logado"));
        /* A função recupera o usuario salva 
        Joao, joao@email.com */
        const boxLogin = document.getElementById("box-login");
        const painel = document.getElementById("painel-cliente");

        /*Trecho qu decide o que sera mostrado na tela */
        
        if (!boxLogin || !painel) return;
        /* Se boxLogin não existir ou se o painel tambem não existir interroper a função(return)*/
        if (usuario){
            boxLogin.style.display="none";
        /*Ocultar o login do usuario*/
            painel.style.display="block";
            /*Exibi o painel do cliente */
            /* Mostrar o nome do cliente*/
            document.getElementById("nome-usuario-logado").innerText = usuario.nome;
            carregarTabelaPedidosClientes(usuario.email);
        }else{
            boxLogin.style.display="block";
            painel.style.display="none";    
        }
    }

    function carregarTabelaPedidosClientes(emailCliente){
        const tbody = document.getElementById("tabela-pedidos-cliente");
        if (!tbody) return;

        const meusPedidos=pedidosRegistrados.filter(p => p.email === emailCliente);

        if(meusPedidos.length === 0){
            tbody.innerHTML="<tr><td colspan='S'>Nenhum pedido encontrado.</td></tr>";
            return;      
        }

        tbody.innerHTML=meusPedidos.map(p => `
            <tr>
                <td>#${p.id}</td>
                <td>#${p.data}</td>
                <td>#${p.itens}</td>
                <td>#${p.total.toFixed(2)}</td>
                <td><strong style="color:var(--sucess-color);">${p.status}</strong></td>
                </tr>
            `).join('');
    }

    function realizarLogout(){
        localStorage.removeItem("usuario_logado");
        verificarSessaoClienteQ();
    }


    /* Area do Vendedor e Relatorio */