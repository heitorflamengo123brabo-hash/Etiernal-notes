<!DOCTYPE html>
<html lang="pt-BR">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width,initial-scale=1,maximum-scale=1,user-scalable=no" />
<title>Notas</title>
<style>
:root{--acc:#38d6ff;--acc-rgb:56,214,255;--panel:#060b10;--card:#080e14}
*{box-sizing:border-box;-webkit-tap-highlight-color:transparent}
html,body{height:100%;margin:0;font-family:system-ui,-apple-system,"Segoe UI",Roboto,sans-serif;overflow:hidden;background:#f8f9fb;color:#111}
button{font-family:inherit}
svg{display:block;flex-shrink:0}
#notesApp{position:fixed;inset:0;display:flex;flex-direction:column;background:#f8f9fb}
.notes-top{padding:14px 18px 10px;background:#fff;border-bottom:1px solid #e5e7eb}
.notes-top h1{margin:0;font-size:19px;font-weight:700;color:#111;display:flex;align-items:center;gap:8px}
.notes-top small{display:block;font-size:11px;color:#6b7280;margin-top:2px}
#noteEditor{flex:1;width:100%;border:none;outline:none;resize:none;padding:16px;font-size:15px;line-height:1.55;background:#f8f9fb;color:#111;font-family:inherit}
.notes-bottom{padding:10px 16px;background:#fff;border-top:1px solid #e5e7eb;display:flex;justify-content:space-between;align-items:center;font-size:11px;color:#6b7280}
#panelOverlay{position:fixed;inset:0;background:rgba(0,0,0,.55);backdrop-filter:blur(3px);display:none;z-index:50;padding:10px;align-items:center;justify-content:center}
#panelOverlay.open{display:flex}
.panel{width:100%;max-width:420px;height:100%;max-height:800px;background:var(--panel);border:1px solid rgba(var(--acc-rgb),.5);border-radius:24px;box-shadow:0 0 40px rgba(var(--acc-rgb),.3),0 0 90px rgba(var(--acc-rgb),.15),inset 0 0 40px rgba(var(--acc-rgb),.05);display:flex;flex-direction:column;overflow:hidden;position:relative}
.panel.minimized{height:auto;width:auto;max-width:260px;border-radius:18px}
.header{display:flex;align-items:center;justify-content:space-between;padding:12px 14px;border-bottom:1px solid rgba(var(--acc-rgb),.25);flex-shrink:0;cursor:grab;user-select:none}
.header-left{display:flex;align-items:center;gap:10px}
.header-icon{color:var(--acc);filter:drop-shadow(0 0 8px var(--acc))}
.header-title{font-size:12px;font-weight:800;text-transform:uppercase;letter-spacing:.14em;line-height:1;color:var(--acc);text-shadow:0 0 10px rgba(var(--acc-rgb),.85)}
.header-brand{margin-top:3px;font-size:8px;font-weight:700;letter-spacing:.3em;color:#64748b;text-transform:uppercase}
.header-actions{display:flex;gap:6px}
.close-btn{width:32px;height:32px;border-radius:50%;background:#0b1319;border:1px solid rgba(var(--acc-rgb),.3);color:#94a3b8;display:flex;align-items:center;justify-content:center;cursor:pointer;font-size:14px;font-weight:800}
.body{flex:1;min-height:0;display:flex}
.panel.minimized .body{display:none}
.side{width:52px;padding:12px 0;border-right:1px solid rgba(var(--acc-rgb),.15);display:flex;flex-direction:column;align-items:center;gap:10px;overflow-y:auto;flex-shrink:0}
.nav-btn{width:38px;height:38px;border-radius:50%;border:1px solid rgba(var(--acc-rgb),.22);background:#0b1319;color:#64748b;display:flex;align-items:center;justify-content:center;cursor:pointer;flex-shrink:0}
.nav-btn.active{background:var(--acc);border-color:transparent;color:#000;box-shadow:0 0 16px var(--acc),0 0 32px rgba(var(--acc-rgb),.55)}
.content{flex:1;overflow-y:auto;padding:12px;min-width:0}
.content::-webkit-scrollbar,.side::-webkit-scrollbar{width:4px}
.content::-webkit-scrollbar-thumb,.side::-webkit-scrollbar-thumb{background:rgba(var(--acc-rgb),.25);border-radius:4px}
.card{background:var(--card);border:1px solid rgba(var(--acc-rgb),.2);border-radius:20px;padding:13px;margin-bottom:10px;display:flex;align-items:center;justify-content:space-between;gap:10px}
.card.active{border-color:rgba(var(--acc-rgb),.7);box-shadow:0 0 16px rgba(var(--acc-rgb),.3)}
.card.col{flex-direction:column;align-items:stretch}
.card-title{font-size:13px;font-weight:700;color:#fff}
.card-sub{font-size:11px;color:#64748b;margin-top:2px}
.sw{width:44px;height:24px;border-radius:999px;border:none;background:#1a2733;position:relative;cursor:pointer;flex-shrink:0}
.sw.on{background:var(--acc);box-shadow:0 0 14px rgba(var(--acc-rgb),.7)}
.sw i{position:absolute;top:2px;left:2px;width:20px;height:20px;border-radius:50%;background:#fff;transition:left .18s ease}
.sw.on i{left:calc(100% - 22px)}
.slider-head{display:flex;align-items:center;justify-content:space-between;margin-bottom:8px}
.slider-row{display:flex;align-items:center;gap:10px}
input[type=range]{-webkit-appearance:none;appearance:none;width:100%;height:6px;border-radius:999px;outline:none;background:#1a2733}
input[type=range]::-webkit-slider-thumb{-webkit-appearance:none;appearance:none;width:20px;height:20px;border-radius:50%;background:var(--acc);box-shadow:0 0 12px var(--acc),inset 0 0 4px #fff;cursor:pointer;border:none}
.slider-val{width:36px;text-align:right;font-size:15px;font-weight:800;color:var(--acc)}
.color-row{display:flex;align-items:center;justify-content:space-between;gap:8px;margin-top:10px}
.color-dot{width:42px;height:42px;border-radius:50%;border:none;cursor:pointer;position:relative}
.color-dot.sel{transform:scale(1.12)}
.color-dot.sel::after{content:"";position:absolute;inset:0;border-radius:50%;border:2px solid #fff;pointer-events:none}
.color-name{margin-top:10px;text-align:center;font-size:11px;font-weight:700;letter-spacing:.08em;color:var(--acc)}
.btn{width:100%;border:none;cursor:pointer;font-weight:800;text-transform:uppercase}
.btn-outline{padding:14px;border-radius:18px;background:var(--card);border:1px solid rgba(var(--acc-rgb),.6);color:var(--acc);font-size:12px;letter-spacing:.1em;display:flex;align-items:center;justify-content:center;gap:10px}
.btn-generate{padding:14px;border-radius:999px;background:var(--acc);color:#000;font-size:12px;letter-spacing:.12em;box-shadow:0 0 24px rgba(var(--acc-rgb),.55);display:flex;align-items:center;justify-content:center;gap:8px}
.pill-btn{padding:9px 16px;border-radius:999px;border:none;background:var(--acc);color:#000;font-size:11px;font-weight:800;letter-spacing:.1em;text-transform:uppercase;cursor:pointer;box-shadow:0 0 18px rgba(var(--acc-rgb),.6)}
.upload-card{background:var(--card);border:1px solid rgba(var(--acc-rgb),.22);border-radius:20px;padding:18px 14px;margin-bottom:10px;display:flex;flex-direction:column;align-items:center;text-align:center}
.upload-box{width:58px;height:58px;border-radius:16px;background:rgba(var(--acc-rgb),.1);border:1px solid rgba(var(--acc-rgb),.55);box-shadow:0 0 24px rgba(var(--acc-rgb),.35);color:var(--acc);display:flex;align-items:center;justify-content:center;margin-bottom:10px}
.upload-title{font-size:14px;font-weight:800;color:#fff}
.upload-sub{font-size:11px;color:#64748b;margin-top:4px;word-break:break-all}
.hs-title{font-size:11px;font-weight:800;letter-spacing:.12em;color:#94a3b8;text-transform:uppercase;margin-bottom:8px}
.hs-item{width:100%;border-radius:14px;padding:11px;margin-bottom:7px;background:#0b1319;border:1px solid rgba(var(--acc-rgb),.15);display:flex;align-items:center;justify-content:space-between;cursor:pointer;text-align:left;color:#fff}
.hs-item .t{font-size:12.5px;font-weight:800}
.hs-item .s{font-size:10px;font-weight:800;letter-spacing:.08em;margin-top:2px}
.hs-radio{width:14px;height:14px;border-radius:50%;border:2px solid #334155;flex-shrink:0}
.info-card{background:var(--card);border:1px solid rgba(var(--acc-rgb),.22);border-radius:20px;padding:12px;margin-bottom:10px;display:flex;align-items:center;gap:10px}
.info-icon{width:44px;height:44px;border-radius:14px;background:rgba(var(--acc-rgb),.1);border:1px solid rgba(var(--acc-rgb),.5);color:var(--acc);display:flex;align-items:center;justify-content:center;flex-shrink:0}
.info-title{font-size:11.5px;font-weight:800;letter-spacing:.08em;text-transform:uppercase;color:var(--acc)}
.info-sub{font-size:9.5px;font-weight:700;letter-spacing:.05em;color:#94a3b8;text-transform:uppercase;margin-top:2px}
.info-date{font-size:8.5px;font-weight:700;letter-spacing:.05em;text-transform:uppercase;margin-top:3px;color:rgba(var(--acc-rgb),.7)}
.select-card{background:var(--card);border:1px solid rgba(var(--acc-rgb),.22);border-radius:20px;margin-bottom:10px;overflow:hidden}
.select-head{width:100%;background:transparent;border:none;padding:12px;display:flex;align-items:center;justify-content:space-between;cursor:pointer;color:#fff;text-align:left}
.select-label{display:flex;align-items:center;gap:6px;font-size:10px;font-weight:800;letter-spacing:.1em;color:#64748b;text-transform:uppercase}
.select-value{font-size:16px;font-weight:800;color:#fff;margin-top:3px}
.select-value.sm{font-size:14px;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;max-width:180px}
.badge{display:inline-block;padding:2px 8px;border-radius:999px;font-size:9.5px;font-weight:800;background:rgba(var(--acc-rgb),.15);color:var(--acc);border:1px solid rgba(var(--acc-rgb),.5);margin-right:6px}
.chev{color:var(--acc);transition:transform .2s ease}
.chev.open{transform:rotate(180deg)}
.select-list{padding:0 12px 12px;display:flex;flex-wrap:wrap;gap:7px;max-height:160px;overflow-y:auto}
.select-list.col{flex-direction:column;flex-wrap:nowrap}
.opt-pill{padding:6px 11px;border-radius:999px;font-size:10.5px;font-weight:800;letter-spacing:.05em;text-transform:uppercase;background:#0b1319;color:#94a3b8;border:1px solid rgba(var(--acc-rgb),.2);cursor:pointer}
.opt-pill.active{background:var(--acc);color:#000;border-color:var(--acc)}
.opt-row{width:100%;padding:9px 11px;border-radius:12px;background:#0b1319;border:1px solid rgba(var(--acc-rgb),.15);display:flex;align-items:center;justify-content:space-between;cursor:pointer;color:#fff}
.opt-row.active{background:rgba(var(--acc-rgb),.12);border-color:var(--acc)}
.opt-row .n{font-size:12px;font-weight:700}
.opt-row .h{font-size:10px;font-weight:800;color:var(--acc)}
.footer{display:flex;align-items:center;justify-content:space-between;padding:10px 14px;border-top:1px solid rgba(var(--acc-rgb),.25);flex-shrink:0}
.footer .premium{font-size:9.5px;font-weight:800;letter-spacing:.25em;color:#64748b;text-transform:uppercase}
.logout-btn{display:flex;align-items:center;gap:6px;background:transparent;border:none;cursor:pointer;font-size:9.5px;font-weight:800;letter-spacing:.25em;color:#94a3b8;text-transform:uppercase}
.toast{position:fixed;top:14px;left:50%;transform:translate(-50%,-16px);opacity:0;pointer-events:none;z-index:999;padding:9px 16px;border-radius:999px;background:#0b1319;border:1px solid rgba(var(--acc-rgb),.6);box-shadow:0 0 24px rgba(var(--acc-rgb),.45);color:#fff;font-size:11px;font-weight:700;letter-spacing:.05em;text-transform:uppercase;max-width:92vw;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;transition:opacity .2s ease,transform .2s ease}
.toast.show{opacity:1;transform:translate(-50%,0)}
.lock-card{background:linear-gradient(135deg,#0b1319,#1a0a1a);border:1px solid #ef4444;border-radius:20px;padding:18px;margin-bottom:10px;text-align:center;box-shadow:0 0 24px rgba(239,68,68,.2)}
.lock-icon{font-size:32px;margin-bottom:8px}
.lock-title{font-size:14px;font-weight:800;color:#ef4444;text-transform:uppercase;letter-spacing:.1em;margin-bottom:4px}
.lock-sub{font-size:11px;color:#94a3b8;margin-bottom:14px;line-height:1.4}
.lock-price{font-size:22px;font-weight:900;color:#fff;margin-bottom:14px}
.lock-price small{font-size:12px;color:#94a3b8;font-weight:600}
.lock-btn{padding:12px 20px;border-radius:999px;border:none;background:linear-gradient(90deg,#ef4444,#f59e0b);color:#fff;font-size:12px;font-weight:900;letter-spacing:.1em;text-transform:uppercase;cursor:pointer;box-shadow:0 0 20px rgba(239,68,68,.6)}
#premOverlay{position:fixed;inset:0;background:rgba(0,0,0,.85);backdrop-filter:blur(4px);display:none;z-index:200;padding:16px;align-items:center;justify-content:center}
#premOverlay.open{display:flex}
.prem-box{width:100%;max-width:380px;background:var(--panel);border:1px solid var(--acc);border-radius:22px;padding:20px;box-shadow:0 0 40px rgba(var(--acc-rgb),.4),inset 0 0 40px rgba(var(--acc-rgb),.05);max-height:90vh;overflow-y:auto}
.prem-title{font-size:15px;font-weight:900;color:var(--acc);text-transform:uppercase;letter-spacing:.12em;margin-bottom:4px;text-shadow:0 0 10px rgba(var(--acc-rgb),.7)}
.prem-sub{font-size:11px;color:#94a3b8;margin-bottom:16px;line-height:1.5}
.prem-pix{background:#0b1319;border:1px solid rgba(var(--acc-rgb),.35);border-radius:14px;padding:12px;margin-bottom:12px}
.prem-pix-label{font-size:9.5px;color:#64748b;font-weight:800;letter-spacing:.12em;text-transform:uppercase;margin-bottom:6px}
.prem-pix-key{font-family:ui-monospace,monospace;font-size:11px;font-weight:700;color:#fff;word-break:break-all;line-height:1.5}
.prem-copy{margin-top:8px;padding:6px 12px;border-radius:8px;border:none;background:var(--acc);color:#000;font-size:10px;font-weight:800;letter-spacing:.06em;cursor:pointer}
.prem-input{width:100%;padding:12px 14px;border-radius:12px;background:#0b1319;border:1px solid rgba(var(--acc-rgb),.35);color:#fff;font-size:13px;outline:none;font-family:inherit}
.prem-input::placeholder{color:#475569}
.prem-err{color:#ef4444;font-size:11px;font-weight:700;margin-top:6px;min-height:14px}
.prem-actions{display:flex;gap:8px;margin-top:14px}
.prem-btn-cancel{flex:1;padding:12px;border-radius:12px;border:1px solid rgba(var(--acc-rgb),.3);background:transparent;color:#94a3b8;font-size:11px;font-weight:800;letter-spacing:.06em;cursor:pointer}
.prem-btn-confirm{flex:1;padding:12px;border-radius:12px;border:none;background:var(--acc);color:#000;font-size:11px;font-weight:800;letter-spacing:.06em;cursor:pointer;box-shadow:0 0 16px rgba(var(--acc-rgb),.5)}
.prem-info{background:rgba(var(--acc-rgb),.06);border:1px solid rgba(var(--acc-rgb),.25);border-radius:12px;padding:10px;margin-bottom:12px;font-size:10px;color:#94a3b8;line-height:1.5}
.prem-info b{color:var(--acc)}
.prem-warn{font-size:9.5px;color:#475569;margin-top:14px;text-align:center;line-height:1.5}
</style>
</head>
<body>

<div id="notesApp">
  <div class="notes-top">
    <h1>
      <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#f59e0b" stroke-width="2"><path d="M4 4h16v16H4z"/><path d="M8 8h8M8 12h8M8 16h5"/></svg>
      Notas
    </h1>
    <small>Salvo automaticamente</small>
  </div>
  <textarea id="noteEditor" placeholder="Escreva uma nota..."></textarea>
  <div class="notes-bottom">
    <span id="noteCount">0 caracteres</span>
    <span>Hoje</span>
  </div>
</div>

<div id="panelOverlay">
  <div class="panel" id="panelBox">
    <div class="header" id="panelHeader">
      <div class="header-left">
        <span class="header-icon" id="headerIcon"></span>
        <div>
          <div class="header-title" id="headerTitle">AIMBOT</div>
          <div class="header-brand">ETERNAL AUXILIO</div>
        </div>
      </div>
      <div class="header-actions">
        <button class="close-btn" id="btnMinPanel">–</button>
        <button class="close-btn" id="btnClosePanel">✕</button>
      </div>
    </div>
    <div class="body">
      <div class="side" id="sideNav"></div>
      <div class="content" id="tabContent"></div>
    </div>
    <div class="footer">
      <span class="premium" id="premiumStatus">PREMIUM</span>
      <button class="logout-btn" id="btnExit">SAIR</button>
    </div>
  </div>
</div>

<div id="premOverlay">
  <div class="prem-box">
    <div class="prem-title">DESBLOQUEAR PREMIUM</div>
    <div class="prem-sub">Sensi dos Famosos + IA Geradora de Key. Pague via Pix e receba sua key de liberação.</div>

    <div class="prem-pix">
      <div class="prem-pix-label">CHAVE PIX (R$ 0,50)</div>
      <div class="prem-pix-key">b99f53cd-018e-4610-b2fb-24724e12a08a</div>
      <button class="prem-copy" onclick="copyPixKey()">COPIAR CHAVE</button>
    </div>

    <div class="prem-info">
      Após o pagamento, envie o comprovante no <b>PV do TikTok @16alexfp</b>.<br>
      Ele vai te mandar a <b>key de liberação</b>. Cole abaixo.
    </div>

    <div style="font-size:10px;color:#64748b;font-weight:800;letter-spacing:.1em;text-transform:uppercase;margin-bottom:6px;">INSERIR KEY DE LIBERAÇÃO</div>
    <input id="premKeyInput" class="prem-input" type="text" placeholder="Cole sua key aqui..." autocomplete="off" autocapitalize="off" spellcheck="false">
    <div id="premErr" class="prem-err"></div>

    <div class="prem-actions">
      <button class="prem-btn-cancel" onclick="closePremiumModal()">CANCELAR</button>
      <button class="prem-btn-confirm" onclick="confirmPremiumKey()">CONFIRMAR</button>
    </div>

    <div class="prem-warn">
      Dúvidas ou liberação manual: chame no TikTok <b style="color:var(--acc)">@16alexfp</b>.
    </div>
  </div>
</div>

<div id="toast" class="toast"></div>

<script>
(function(){
  "use strict";

  var mem = {};
  var storage = {
    get: function(k){ try { return localStorage.getItem(k); } catch(e){ return mem[k] ?? null; } },
    set: function(k,v){ try { localStorage.setItem(k,v); } catch(e){ mem[k] = v; } }
  };

  var CORES = [
    { id:"rosa",  nome:"Rosa Neon",       hex:"#ec008c", rgb:"236,0,140" },
    { id:"roxo",  nome:"Roxo Neon",       hex:"#9b2cfa", rgb:"155,44,250" },
    { id:"ciano", nome:"Azul Claro Neon", hex:"#38d6ff", rgb:"56,214,255" },
    { id:"verde", nome:"Verde Neon",      hex:"#34e02c", rgb:"52,224,44" },
    { id:"azul",  nome:"Azul Escuro",     hex:"#223088", rgb:"34,48,136" }
  ];

  var ABAS = [
    { id:"aimbot",   nome:"AIMBOT",   icon:"crosshair" },
    { id:"precisao", nome:"PRECISÃO", icon:"zap" },
    { id:"diversos", nome:"DIVERSOS", icon:"grid" },
    { id:"protecao", nome:"PROTEÇÃO", icon:"shield" },
    { id:"injecao",  nome:"INJEÇÃO",  icon:"sparkles" },
    { id:"gerador",  nome:"GERADOR",  icon:"smartphone" },
    { id:"keygen",   nome:"KEY IA",   icon:"key" }
  ];

  var MARCAS = ["ASUS","SAMSUNG","XIAOMI","REDMI","POCO","REALME","ONEPLUS","MOTOROLA","APPLE","HUAWEI","HONOR","OPPO","VIVO","INFINIX","TECNO","GOOGLE","NOTHING","IQOO","BLACKSHARK","NUBIA","SONY"];

  var MODELOS = {
    ASUS:[{nome:"ROG Phone 8 Pro",hz:"165Hz"},{nome:"ROG Phone 7",hz:"165Hz"},{nome:"ROG Phone 6",hz:"165Hz"},{nome:"Zenfone 11 Ultra",hz:"144Hz"}],
    SAMSUNG:[{nome:"Galaxy S24 Ultra",hz:"120Hz"},{nome:"Galaxy S24+",hz:"120Hz"},{nome:"Galaxy S24",hz:"120Hz"},{nome:"Galaxy A55",hz:"120Hz"}],
    XIAOMI:[{nome:"Xiaomi 14 Ultra",hz:"120Hz"},{nome:"Xiaomi 14",hz:"120Hz"},{nome:"Xiaomi 13T Pro",hz:"144Hz"}],
    REDMI:[{nome:"Redmi Note 13 Pro+",hz:"120Hz"},{nome:"Redmi Note 13 Pro",hz:"120Hz"},{nome:"Redmi K70 Pro",hz:"120Hz"}],
    POCO:[{nome:"POCO F6 Pro",hz:"120Hz"},{nome:"POCO F6",hz:"120Hz"},{nome:"POCO X6 Pro",hz:"120Hz"}],
    REALME:[{nome:"Realme GT 6",hz:"120Hz"},{nome:"Realme GT 5 Pro",hz:"144Hz"},{nome:"Realme 12 Pro+",hz:"120Hz"}],
    ONEPLUS:[{nome:"OnePlus 12",hz:"120Hz"},{nome:"OnePlus 11",hz:"120Hz"},{nome:"OnePlus Nord 4",hz:"120Hz"}],
    MOTOROLA:[{nome:"Edge 50 Ultra",hz:"144Hz"},{nome:"Edge 50 Pro",hz:"144Hz"},{nome:"Moto G84",hz:"120Hz"}],
    APPLE:[{nome:"iPhone 15 Pro Max",hz:"120Hz"},{nome:"iPhone 15",hz:"60Hz"},{nome:"iPhone 14",hz:"60Hz"}],
    HUAWEI:[{nome:"P60 Pro",hz:"120Hz"},{nome:"Nova 12",hz:"120Hz"}],
    HONOR:[{nome:"Magic6 Pro",hz:"120Hz"},{nome:"Honor 90 Pro",hz:"120Hz"}],
    OPPO:[{nome:"Find X7 Ultra",hz:"120Hz"},{nome:"Reno 12 Pro",hz:"120Hz"}],
    VIVO:[{nome:"X100 Pro",hz:"120Hz"},{nome:"V30 Pro",hz:"120Hz"}],
    INFINIX:[{nome:"GT 20 Pro",hz:"144Hz"},{nome:"Zero 30",hz:"144Hz"}],
    TECNO:[{nome:"Camon 30 Pro",hz:"120Hz"},{nome:"Pova 6",hz:"120Hz"}],
    GOOGLE:[{nome:"Pixel 8 Pro",hz:"120Hz"},{nome:"Pixel 8",hz:"120Hz"}],
    NOTHING:[{nome:"Phone (2a)",hz:"120Hz"},{nome:"Phone (2)",hz:"120Hz"}],
    IQOO:[{nome:"iQOO 12",hz:"144Hz"},{nome:"iQOO Neo 9 Pro",hz:"144Hz"}],
    BLACKSHARK:[{nome:"Black Shark 5 Pro",hz:"144Hz"},{nome:"Black Shark 5",hz:"144Hz"}],
    NUBIA:[{nome:"RedMagic 9 Pro",hz:"120Hz"},{nome:"RedMagic 8 Pro",hz:"120Hz"}],
    SONY:[{nome:"Xperia 1 V",hz:"120Hz"},{nome:"Xperia 5 V",hz:"120Hz"}]
  };

  var FAMOSOS = [
    { id:"nobru",    nome:"Nobru",    dpi:480, geral:200, pv:190, m2:180, m4:170, awm:140, ol:130 },
    { id:"cerol",    nome:"Cerol",    dpi:520, geral:190, pv:180, m2:170, m4:160, awm:130, ol:120 },
    { id:"piuzinho", nome:"Piuzinho", dpi:600, geral:200, pv:200, m2:190, m4:180, awm:150, ol:140 },
    { id:"bak",      nome:"BAK",      dpi:560, geral:196, pv:184, m2:176, m4:164, awm:136, ol:124 },
    { id:"looud",    nome:"Looud",    dpi:640, geral:200, pv:190, m2:180, m4:170, awm:140, ol:130 },
    { id:"prozin",   nome:"Prozin",   dpi:500, geral:192, pv:180, m2:172, m4:160, awm:132, ol:120 },
    { id:"raul",     nome:"Raul",     dpi:520, geral:188, pv:176, m2:168, m4:156, awm:128, ol:116 },
    { id:"pedrinho", nome:"Pedrinho", dpi:480, geral:200, pv:192, m2:184, m4:172, awm:144, ol:132 },
    { id:"fiuza",    nome:"Fiuza",    dpi:560, geral:190, pv:180, m2:170, m4:160, awm:130, ol:120 },
    { id:"jow",      nome:"Jow",      dpi:600, geral:200, pv:196, m2:188, m4:176, awm:148, ol:136 },
    { id:"dudu",     nome:"Dudu",     dpi:540, geral:192, pv:184, m2:176, m4:164, awm:136, ol:124 },
    { id:"kira",     nome:"Kira",     dpi:520, geral:190, pv:180, m2:172, m4:160, awm:132, ol:120 },
    { id:"sliver",   nome:"Sliver",   dpi:480, geral:188, pv:176, m2:168, m4:156, awm:128, ol:116 },
    { id:"elgato",   nome:"ElGato",   dpi:560, geral:194, pv:186, m2:176, m4:164, awm:136, ol:124 },
    { id:"will",     nome:"Will",     dpi:600, geral:196, pv:188, m2:180, m4:168, awm:140, ol:128 }
  ];

  var ADMIN_KEYS = ["16alexfp"];

  // ⚠️ IGUAL ao admin.html. Se mudar aqui, mude lá.
  var PREMIUM_SECRET = "eternal-paywall-16alexfp-2026";
  var PREMIUM_PREFIX = "0000";

  function fnv1a(str, seed){
    var h = seed >>> 0;
    for (var i = 0; i < str.length; i++){
      h ^= str.charCodeAt(i);
      h = Math.imul(h, 16777619) >>> 0;
    }
    return h >>> 0;
  }
  function hash128(str){
    var a = fnv1a(str, 0x811c9dc5);
    var b = fnv1a(str + "|a", a);
    var c = fnv1a(str + "|b", b);
    var d = fnv1a(str + "|c", c);
    function pad(v){ return ("00000000" + v.toString(16)).slice(-8); }
    return pad(a) + pad(b) + pad(c) + pad(d);
  }
  function isValidPremiumKey(raw){
    var s = String(raw || "").trim().toUpperCase();
    var m = s.match(/^ET-PREM-([A-Z0-9]{6})$/);
    if (!m) return null;
    var code = m[1];
    var h = hash128(code + PREMIUM_SECRET);
    if (h.indexOf(PREMIUM_PREFIX) !== 0) return null;
    return s;
  }

  var PIX_KEY = "b99f53cd-018e-4610-b2fb-24724e12a08a";

  var ICONS = {
    crosshair:'<circle cx="12" cy="12" r="10"/><line x1="22" y1="12" x2="18" y2="12"/><line x1="6" y1="12" x2="2" y2="12"/><line x1="12" y1="6" x2="12" y2="2"/><line x1="12" y1="22" x2="12" y2="18"/>',
    zap:'<polygon points="13 2 3 14 12 14 11 22 21 10 12 10 13 2"/>',
    grid:'<rect x="3" y="3" width="7" height="7" rx="1.5"/><rect x="14" y="3" width="7" height="7" rx="1.5"/><rect x="14" y="14" width="7" height="7" rx="1.5"/><rect x="3" y="14" width="7" height="7" rx="1.5"/>',
    shield:'<path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/>',
    sparkles:'<path d="M12 3l1.9 5.8L20 11l-6.1 2.2L12 19l-1.9-5.8L4 11l6.1-2.2z"/><path d="M5 3v4M3 5h4M19 17v4M17 19h4"/>',
    smartphone:'<rect x="6" y="2" width="12" height="20" rx="2.5"/><line x1="12" y1="18" x2="12.01" y2="18"/>',
    upload:'<path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"/><polyline points="17 8 12 3 7 8"/><line x1="12" y1="3" x2="12" y2="15"/>',
    chevronDown:'<polyline points="6 9 12 15 18 9"/>',
    cpu:'<rect x="4" y="4" width="16" height="16" rx="2"/><rect x="9" y="9" width="6" height="6"/><line x1="9" y1="1" x2="9" y2="4"/><line x1="15" y1="1" x2="15" y2="4"/><line x1="9" y1="20" x2="9" y2="23"/><line x1="15" y1="20" x2="15" y2="23"/><line x1="20" y1="9" x2="23" y2="9"/><line x1="20" y1="14" x2="23" y2="14"/><line x1="1" y1="9" x2="4" y2="9"/><line x1="1" y1="14" x2="4" y2="14"/>',
    key:'<circle cx="7.5" cy="15.5" r="5.5"/><path d="M21 2l-9.6 9.6"/><path d="M15.5 7.5l3 3L22 7l-3-3"/>',
    target:'<circle cx="12" cy="12" r="10"/><circle cx="12" cy="12" r="6"/><circle cx="12" cy="12" r="2"/>'
  };

  function icon(name,size){
    size = size || 18;
    return '<svg xmlns="http://www.w3.org/2000/svg" width="'+size+'" height="'+size+'" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">'+(ICONS[name]||'')+'</svg>';
  }

  function getSavedPremium(){
    var v = storage.get("eternal_premium");
    if(!v) return { unlocked:false, key:null, isAdmin:false };
    if(v === "admin") return { unlocked:true, key:"admin", isAdmin:true };
    return { unlocked:true, key:v, isAdmin:false };
  }

  var _prem = getSavedPremium();

  var state = {
    tab: "aimbot",
    accentIdx: 2,
    minimized: false,
    premiumUnlocked: _prem.unlocked,
    premiumKey: _prem.key,
    isAdmin: _prem.isAdmin,
    flags: {
      aimbot:true, precisaos:false, norecoil:false,
      semRecuo:false, precisaoMira:false, headTracking:false, headshot:false,
      fps120:false, hz240:false, otimizacao:false, desempenho:false, velocidade:false,
      antiban:true, antireport:false, antiblack:false
    },
    fov: 1,
    protecao: 50,
    hsMode: "hs100",
    fileName: null,
    marca: "ASUS",
    modeloIdx: 0,
    famoso: null,
    showMarca: false,
    showModelo: false,
    lastKey: null
  };

  function applyAccent(){
    var c = CORES[state.accentIdx];
    document.documentElement.style.setProperty("--acc", c.hex);
    document.documentElement.style.setProperty("--acc-rgb", c.rgb);
  }

  var toastTimer = null;
  function showToast(msg){
    var el = document.getElementById("toast");
    if(!el) return;
    el.textContent = msg;
    el.classList.add("show");
    clearTimeout(toastTimer);
    toastTimer = setTimeout(function(){ el.classList.remove("show"); }, 2000);
  }

  function calcHzFactor(hz){
    var n = parseInt(hz) || 60;
    if(n >= 240) return 0.85;
    if(n >= 165) return 0.90;
    if(n >= 144) return 0.93;
    if(n >= 120) return 0.96;
    if(n >= 90)  return 0.98;
    return 1.00;
  }

  function iaCalcularSensi(famoso, modelo){
    var f = calcHzFactor(modelo.hz);
    function adj(v){ return Math.max(60, Math.min(200, Math.round(v * f))); }
    return { geral: adj(famoso.geral), pv: adj(famoso.pv), m2: adj(famoso.m2), m4: adj(famoso.m4), awm: adj(famoso.awm), ol: adj(famoso.ol), dpi: famoso.dpi };
  }

  function hashKey(str){
    var h = 0;
    for(var i = 0; i < str.length; i++){ h = ((h << 5) - h) + str.charCodeAt(i); h |= 0; }
    h = Math.abs(h);
    var hex = h.toString(16).toUpperCase();
    while(hex.length < 6) hex = "0" + hex;
    return hex.slice(0, 6);
  }

  function isPremium(){ return state.premiumUnlocked === true; }

  function openPremiumModal(){
    document.getElementById("premOverlay").classList.add("open");
    document.getElementById("premKeyInput").value = "";
    document.getElementById("premErr").textContent = "";
  }
  function closePremiumModal(){
    document.getElementById("premOverlay").classList.remove("open");
  }

  function copyPixKey(){
    try { navigator.clipboard.writeText(PIX_KEY); } catch(e){}
    showToast("Chave PIX copiada!");
  }

  function confirmPremiumKey(){
    var input = document.getElementById("premKeyInput");
    var err = document.getElementById("premErr");
    var v = (input.value || "").trim();
    if(!v){ err.textContent = "Digite uma key"; return; }

    var vLow = v.toLowerCase();

    if(ADMIN_KEYS.indexOf(vLow) !== -1){
      state.premiumUnlocked = true;
      state.isAdmin = true;
      state.premiumKey = "admin";
      storage.set("eternal_premium", "admin");
      err.textContent = "";
      closePremiumModal();
      showToast("Admin ativado — acesso total");
      renderPanel();
      return;
    }

    var valid = isValidPremiumKey(v);
    if(valid){
      state.premiumUnlocked = true;
      state.isAdmin = false;
      state.premiumKey = valid;
      storage.set("eternal_premium", valid);
      err.textContent = "";
      closePremiumModal();
      showToast("Premium ativado!");
      renderPanel();
      return;
    }

    err.textContent = "Key inválida";
  }

  function renderLock(what){
    return '<div class="lock-card">'+
      '<div class="lock-icon">🔒</div>'+
      '<div class="lock-title">'+what+' · PREMIUM</div>'+
      '<div class="lock-sub">Libere pagando R$ 0,50 no Pix e chamando no PV do TikTok <b style="color:var(--acc)">@16alexfp</b> para receber a key.</div>'+
      '<div class="lock-price">R$ 0,50 <small>PIX</small></div>'+
      '<button class="lock-btn" onclick="openPremiumModal()">DESBLOQUEAR AGORA</button>'+
    '</div>';
  }

  function toggleCard(title, key){
    var on = !!state.flags[key];
    return '<div class="card'+(on?' active':'')+'">'+
      '<span class="card-title">'+title+'</span>'+
      '<button class="sw'+(on?' on':'')+'" onclick="toggleFlag(\''+key+'\')"><i></i></button>'+
    '</div>';
  }

  function rangeFill(val,min,max){
    var pct = ((val-min)/(max-min))*100;
    return 'background:linear-gradient(to right, var(--acc) 0%, var(--acc) '+pct+'%, #1a2733 '+pct+'%, #1a2733 100%)';
  }

  function sliderCard(label, key, val, min, max){
    return '<div class="card col">'+
      '<div class="slider-head"><span class="card-title">'+label+'</span></div>'+
      '<div class="slider-row">'+
        '<input type="range" min="'+min+'" max="'+max+'" value="'+val+'" style="'+rangeFill(val,min,max)+'" oninput="onSlider(\''+key+'\',this)">'+
        '<span class="slider-val" id="val_'+key+'">'+val+'</span>'+
      '</div>'+
    '</div>';
  }

  function renderAimbot(){
    return toggleCard("Aimbot","aimbot")+
      toggleCard("Aumentar Precisão","precisaos")+
      toggleCard("No Recoil","norecoil")+
      sliderCard("FOV","fov",state.fov,1,100)+
      '<button class="btn btn-outline" onclick="abrirFreeFire()">'+icon("upload",16)+'<span>INJETAR DNS 👻</span></button>';
  }

  function renderPrecisao(){
    var dots = CORES.map(function(c,i){
      var sel = state.accentIdx === i;
      var shadow = sel
        ? 'box-shadow:0 0 0 3px rgba('+c.rgb+',.35),0 0 24px '+c.hex+',0 0 40px rgba('+c.rgb+',.5);'
        : 'box-shadow:0 0 12px rgba('+c.rgb+',.55);';
      return '<button class="color-dot'+(sel?' sel':'')+'" style="background:'+c.hex+';'+shadow+'" onclick="setAccent('+i+')"></button>';
    }).join("");
    return toggleCard("Sem Recuo","semRecuo")+
      toggleCard("Precisão Em Mira","precisaoMira")+
      toggleCard("HeadTracking AIM","headTracking")+
      toggleCard("Headshot","headshot")+
      '<div class="card col"><div class="card-title">Cor do Painel</div>'+
      '<div class="color-row">'+dots+'</div>'+
      '<div class="color-name">'+CORES[state.accentIdx].nome+'</div></div>';
  }

  function renderDiversos(){
    return toggleCard("Forçar 120 FPS","fps120")+
      toggleCard("240 Hz","hz240")+
      toggleCard("Otimização Rápida","otimizacao")+
      toggleCard("100% Desempenho","desempenho")+
      toggleCard("+ Velocidade","velocidade");
  }

  function renderProtecao(){
    return toggleCard("Anti-Ban","antiban")+
      toggleCard("Anti-Report","antireport")+
      toggleCard("Anti-Black","antiblack")+
      sliderCard("Proteção","protecao",state.protecao,0,100);
  }

  function renderInjecao(){
    var hsOpts = [
      { id:"hs100", title:"100% HS", sub:"FULL VERMELHO", color:"#ef4444", rgb:"239,68,68" },
      { id:"hs90",  title:"90% HS",  sub:"AGRESSIVO",     color:null,      rgb:null },
      { id:"hs80",  title:"80% HS",  sub:"EQUILIBRADO",   color:null,      rgb:null }
    ];
    var hsHtml = hsOpts.map(function(opt){
      var sel = state.hsMode === opt.id;
      var base = opt.color || "var(--acc)";
      var rgb = opt.rgb || "var(--acc-rgb)";
      return '<button class="hs-item" style="'+(sel?'background:rgba('+rgb+',.12);border-color:'+base+';box-shadow:0 0 18px rgba('+rgb+',.5)':'')+'" onclick="setHs(\''+opt.id+'\')">'+
        '<div><div class="t" style="color:'+(sel?base:'#94a3b8')+'">'+opt.title+'</div>'+
        '<div class="s" style="color:'+(sel?'rgba('+rgb+',.85)':'#475569')+'">'+opt.sub+'</div></div>'+
        '<span class="hs-radio" style="'+(sel?'background:'+base+';border-color:'+base+';box-shadow:0 0 10px '+base:'')+'"></span></button>';
    }).join("");
    return '<div class="upload-card"><div class="upload-box">'+icon("upload",24)+'</div>'+
      '<div class="upload-title">Selecione o Arquivo</div>'+
      '<div class="upload-sub">'+(state.fileName || "Toque para escolher um arquivo")+'</div>'+
      '<button class="pill-btn" onclick="selectArquivo()">SELECIONAR ARQUIVO</button></div>'+
      '<div class="card col"><div class="hs-title">PRECISÃO HEADSHOT</div>'+hsHtml+'</div>'+
      '<button class="btn btn-generate" onclick="abrirFreeFire()">INJETAR 🐍</button>';
  }

  function renderFamosoSensi(){
    if(!isPremium()) return renderLock("SENSI DOS FAMOSOS");

    var modelos = MODELOS[state.marca] || [];
    var modelo = modelos[state.modeloIdx] || { nome:"—", hz:"60Hz" };
    var famSel = FAMOSOS.filter(function(f){ return f.id === state.famoso; })[0];
    var grid = FAMOSOS.map(function(f){
      return '<button class="opt-pill'+(state.famoso===f.id?' active':'')+'" onclick="pickFamoso(\''+f.id+'\')">'+f.nome+'</button>';
    }).join("");
    var resultHtml = '';
    if(famSel){
      var r = iaCalcularSensi(famSel, modelo);
      function row(l,v){ return '<div style="display:flex;justify-content:space-between;padding:3px 0;font-size:11px"><span style="color:#94a3b8">'+l+'</span><span style="color:var(--acc);font-weight:800">'+v+'</span></div>'; }
      resultHtml = '<div style="margin-top:10px;padding:10px;border-radius:12px;background:#0b1319;border:1px solid rgba(var(--acc-rgb),.3)">'+
        '<div style="font-size:10px;font-weight:800;color:var(--acc);text-transform:uppercase;margin-bottom:6px">'+famSel.nome+' · '+modelo.nome+' ('+modelo.hz+')</div>'+
        row('Geral',r.geral)+row('Ponto Vermelho',r.pv)+row('Mira 2x',r.m2)+row('Mira 4x',r.m4)+row('AWM',r.awm)+row('Olhar Livre',r.ol)+row('DPI',r.dpi)+
        '<button class="pill-btn" style="margin-top:8px;width:100%" onclick="copySensi()">COPIAR SENSI</button></div>';
    }
    return '<div class="card col"><div class="card-title" style="margin-bottom:4px">IA COPIAR SENSI DE FAMOSOS</div>'+
      '<div class="card-sub" style="margin-bottom:8px">Escala 1–200 · ajustado pelo '+modelo.hz+'</div>'+
      '<div class="select-list" style="padding:0">'+grid+'</div>'+resultHtml+'</div>';
  }

  function renderGerador(){
    var modelos = MODELOS[state.marca] || [];
    var modelo = modelos[state.modeloIdx] || { nome:"—", hz:"—" };
    var marcasHtml = state.showMarca ? '<div class="select-list">'+MARCAS.map(function(m){
      return '<button class="opt-pill'+(m===state.marca?' active':'')+'" onclick="pickMarca(\''+m+'\')">'+m+'</button>';
    }).join("")+'</div>' : '';
    var modelosHtml = state.showModelo ? '<div class="select-list col">'+modelos.map(function(md,i){
      return '<button class="opt-row'+(i===state.modeloIdx?' active':'')+'" onclick="pickModelo('+i+')"><span class="n">'+md.nome+'</span><span class="h">'+md.hz+'</span></button>';
    }).join("")+'</div>' : '';
    return '<div class="info-card"><div class="info-icon">'+icon("target",20)+'</div><div>'+
      '<div class="info-title">GERADOR DE SENSIBILIDADE</div>'+
      '<div class="info-sub">CALIBRE SEU DISPOSITIVO</div>'+
      '<div class="info-date">ESCALA 1–200</div></div></div>'+
      '<div class="select-card"><button class="select-head" onclick="toggleMarca()"><div>'+
      '<div class="select-label">'+icon("smartphone",10)+'<span>MARCA</span></div>'+
      '<div class="select-value">'+state.marca+'</div></div>'+
      '<span class="chev'+(state.showMarca?' open':'')+'">'+icon("chevronDown",16)+'</span></button>'+marcasHtml+'</div>'+
      '<div class="select-card"><button class="select-head" onclick="toggleModelo()"><div style="min-width:0">'+
      '<div class="select-label">'+icon("cpu",10)+'<span>MODELO</span></div>'+
      '<div class="select-value sm">'+modelo.nome+' · '+modelo.hz+'</div></div>'+
      '<div style="display:flex;align-items:center"><span class="badge">'+modelo.hz+'</span>'+
      '<span class="chev'+(state.showModelo?' open':'')+'">'+icon("chevronDown",16)+'</span></div></button>'+modelosHtml+'</div>'+
      renderFamosoSensi()+
      '<button class="btn btn-generate" onclick="gerarSens()">'+icon("sparkles",16)+'<span>GERAR SENSIBILIDADE + DPI</span></button>';
  }

  function renderKeyGen(){
    if(!isPremium()) return renderLock("IA GERADORA DE KEY");

    var famSel = FAMOSOS.filter(function(f){ return f.id === state.famoso; })[0];
    var famGrid = FAMOSOS.map(function(f){
      return '<button class="opt-pill'+(state.famoso===f.id?' active':'')+'" onclick="pickFamoso(\''+f.id+'\')">'+f.nome+'</button>';
    }).join("");
    var lastCard = state.lastKey ? '<div class="card col">'+
      '<div class="card-title">ÚLTIMA KEY</div>'+
      '<div style="margin-top:8px;padding:10px;border-radius:12px;background:#0b1319;border:1px solid rgba(var(--acc-rgb),.4);font-family:monospace;font-size:13px;font-weight:800;color:var(--acc);text-align:center;word-break:break-all">'+state.lastKey+'</div>'+
      '<button class="pill-btn" style="margin-top:8px;width:100%" onclick="copyKey()">COPIAR KEY</button></div>' : '';
    return '<div class="info-card"><div class="info-icon">'+icon("key",20)+'</div><div>'+
      '<div class="info-title">IA GERADORA DE KEY</div>'+
      '<div class="info-sub">BASEADA NO FAMOSO + DISPOSITIVO</div></div></div>'+
      '<div class="card col"><div class="card-title" style="margin-bottom:8px">FAMOSO BASE · '+(famSel?famSel.nome:'—')+'</div>'+
      '<div class="select-list" style="padding:0">'+famGrid+'</div></div>'+
      lastCard+
      '<button class="btn btn-generate" onclick="gerarKeyIA()">'+icon("sparkles",16)+'<span>GERAR KEY IA</span></button>';
  }

  function renderTabContent(){
    switch(state.tab){
      case "aimbot": return renderAimbot();
      case "precisao": return renderPrecisao();
      case "diversos": return renderDiversos();
      case "protecao": return renderProtecao();
      case "injecao": return renderInjecao();
      case "gerador": return renderGerador();
      case "keygen": return renderKeyGen();
      default: return renderAimbot();
    }
  }

  function renderPanel(){
    applyAccent();
    var aba = ABAS.filter(function(a){ return a.id === state.tab; })[0] || ABAS[0];
    document.getElementById("headerIcon").innerHTML = icon(aba.icon, 20);
    document.getElementById("headerTitle").textContent = aba.nome;
    document.getElementById("sideNav").innerHTML = ABAS.map(function(a){
      return '<button class="nav-btn'+(a.id===state.tab?' active':'')+'" onclick="switchTab(\''+a.id+'\')">'+icon(a.icon,16)+'</button>';
    }).join("");
    document.getElementById("tabContent").innerHTML = renderTabContent();
    document.getElementById("panelBox").classList.toggle("minimized", state.minimized);
    var ps = document.getElementById("premiumStatus");
    if(ps){
      ps.textContent = state.isAdmin ? "PREMIUM · ADMIN" : (state.premiumUnlocked ? "PREMIUM · ATIVO" : "PREMIUM · BLOQUEADO");
      ps.style.color = state.premiumUnlocked ? "var(--acc)" : "#64748b";
    }
  }

  function openPanel(){
    document.getElementById("panelOverlay").classList.add("open");
    state.minimized = false;
    renderPanel();
  }
  function closePanel(){
    document.getElementById("panelOverlay").classList.remove("open");
  }

  function switchTab(id){ state.tab = id; state.showMarca = false; state.showModelo = false; renderPanel(); }
  function toggleFlag(k){ state.flags[k] = !state.flags[k]; renderPanel(); }
  function setAccent(i){ state.accentIdx = i; renderPanel(); }
  function onSlider(key, el){
    var v = Number(el.value);
    state[key] = v;
    var valEl = document.getElementById("val_"+key);
    if(valEl) valEl.textContent = String(v);
    el.setAttribute("style", rangeFill(v, Number(el.min), Number(el.max)));
  }
  function setHs(id){ state.hsMode = id; renderPanel(); }
  function selectArquivo(){ state.fileName = "auxilio_config.eternal"; renderPanel(); showToast("Arquivo selecionado"); }
  function toggleMarca(){ state.showMarca = !state.showMarca; state.showModelo = false; renderPanel(); }
  function pickMarca(m){ state.marca = m; state.modeloIdx = 0; state.showMarca = false; renderPanel(); }
  function toggleModelo(){ state.showModelo = !state.showModelo; state.showMarca = false; renderPanel(); }
  function pickModelo(i){ state.modeloIdx = i; state.showModelo = false; renderPanel(); }
  function pickFamoso(id){ state.famoso = (state.famoso===id)?null:id; renderPanel(); }

  function copySensi(){
    if(!state.famoso) return;
    var famSel = FAMOSOS.filter(function(f){ return f.id===state.famoso; })[0];
    var modelo = (MODELOS[state.marca]||[])[state.modeloIdx] || { nome:"—", hz:"60Hz" };
    var r = iaCalcularSensi(famSel, modelo);
    var txt = famSel.nome+' · '+modelo.nome+' ('+modelo.hz+')\nGeral: '+r.geral+'\nPonto Vermelho: '+r.pv+'\nMira 2x: '+r.m2+'\nMira 4x: '+r.m4+'\nAWM: '+r.awm+'\nOlhar Livre: '+r.ol+'\nDPI: '+r.dpi;
    try { navigator.clipboard.writeText(txt); } catch(e){}
    showToast("Sensi copiada!");
  }

  function gerarSens(){
    var sens = Math.floor(Math.random()*141)+60;
    var dpi = [480,520,640,720,800][Math.floor(Math.random()*5)];
    showToast("Sens "+sens+" · DPI "+dpi);
  }

  function gerarKeyIA(){
    if(!isPremium()){ openPremiumModal(); return; }
    if(!state.famoso){ showToast("Escolha um famoso"); return; }
    var famSel = FAMOSOS.filter(function(f){ return f.id===state.famoso; })[0];
    var modelo = (MODELOS[state.marca]||[])[state.modeloIdx] || { nome:"—", hz:"60Hz" };
    var r = iaCalcularSensi(famSel, modelo);
    var h = hashKey([famSel.id,state.marca,modelo.nome,modelo.hz,r.geral,r.pv].join("|"));
    var key = "ET-"+famSel.nome.toUpperCase().replace(/[^A-Z0-9]/g,"").slice(0,6)+"-"+state.marca.slice(0,5)+"-"+String(modelo.hz).replace(/[^0-9]/g,"")+"HZ-"+h;
    state.lastKey = key;
    renderPanel();
    showToast("Key gerada!");
  }

  function copyKey(){
    if(!state.lastKey) return;
    try { navigator.clipboard.writeText(state.lastKey); } catch(e){}
    showToast("Key copiada!");
  }

  function abrirFreeFire(){
    var ua = navigator.userAgent || "";
    if(!/android/i.test(ua)){ showToast("Só funciona no Android"); return; }
    showToast("Abrindo Free Fire...");
    var urls = ["market://launch?id=com.dts.freefireth","market://launch?id=com.dts.freefiremax","market://details?id=com.dts.freefireth","https://play.google.com/store/apps/details?id=com.dts.freefireth"];
    var idx = 0;
    (function tentar(){
      if(idx >= urls.length) return;
      var u = urls[idx++];
      var a = document.createElement("a");
      a.href = u; a.style.display = "none";
      document.body.appendChild(a); a.click(); document.body.removeChild(a);
      setTimeout(function(){ if(document.visibilityState==="visible") tentar(); }, 700);
    })();
  }

  var editor = document.getElementById("noteEditor");
  editor.addEventListener("input", function(){
    document.getElementById("noteCount").textContent = editor.value.length + " caracteres";
    if(/eternal/i.test(editor.value)){
      openPanel();
      editor.value = editor.value.replace(/eternal/ig, "");
      document.getElementById("noteCount").textContent = editor.value.length + " caracteres";
    }
  });

  (function(){
    var box = document.getElementById("panelBox");
    var header = document.getElementById("panelHeader");
    var dragging = false, startX = 0, startY = 0, origX = 0, origY = 0;
    header.addEventListener("touchstart", function(e){
      if(e.target.closest("button")) return;
      dragging = true;
      startX = e.touches[0].clientX; startY = e.touches[0].clientY;
      var r = box.getBoundingClientRect();
      origX = r.left; origY = r.top;
      box.style.position = "fixed";
      box.style.left = origX + "px"; box.style.top = origY + "px";
      box.style.margin = "0"; box.style.transform = "none";
      box.style.width = r.width + "px"; box.style.height = r.height + "px";
    }, {passive:true});
    header.addEventListener("touchmove", function(e){
      if(!dragging) return;
      box.style.left = (origX + (e.touches[0].clientX - startX)) + "px";
      box.style.top = (origY + (e.touches[0].clientY - startY)) + "px";
    }, {passive:true});
    header.addEventListener("touchend", function(){ dragging = false; });
  })();

  document.getElementById("btnClosePanel").addEventListener("click", closePanel);
  document.getElementById("btnExit").addEventListener("click", closePanel);
  document.getElementById("btnMinPanel").addEventListener("click", function(){
    state.minimized = !state.minimized;
    renderPanel();
  });

  window.switchTab = switchTab;
  window.toggleFlag = toggleFlag;
  window.setAccent = setAccent;
  window.onSlider = onSlider;
  window.setHs = setHs;
  window.selectArquivo = selectArquivo;
  window.toggleMarca = toggleMarca;
  window.pickMarca = pickMarca;
  window.toggleModelo = toggleModelo;
  window.pickModelo = pickModelo;
  window.pickFamoso = pickFamoso;
  window.copySensi = copySensi;
  window.gerarSens = gerarSens;
  window.gerarKeyIA = gerarKeyIA;
  window.copyKey = copyKey;
  window.abrirFreeFire = abrirFreeFire;
  window.openPremiumModal = openPremiumModal;
  window.closePremiumModal = closePremiumModal;
  window.confirmPremiumKey = confirmPremiumKey;
  window.copyPixKey = copyPixKey;

  applyAccent();
  renderPanel();
})();
</script>
</body>
</html>
