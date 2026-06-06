// ===== ANIMAÇÃO SCROLL =====
const els = document.querySelectorAll('.fade');

function revealOnScroll() {
    const trigger = window.innerHeight * 0.88;
    els.forEach(el => {
        if (el.getBoundingClientRect().top < trigger) {
            el.classList.add('show');
        }
    });
}
window.addEventListener('scroll', revealOnScroll, { passive: true });
revealOnScroll();

// ===== DATA MÍNIMA (hoje) =====
const inputData = document.getElementById('data');
if (inputData) {
    const hoje = new Date().toISOString().split('T')[0];
    inputData.setAttribute('min', hoje);
}

// ===== FORMULÁRIO DE AGENDAMENTO =====
const form = document.getElementById('formAgendamento');
const msg  = document.getElementById('msgRetorno');

if (form) {
    form.addEventListener('submit', async (e) => {
        e.preventDefault();

        const agendamento = {
            nome:     document.getElementById('nome').value.trim(),
            telefone: document.getElementById('telefone').value.trim(),
            servico:  document.getElementById('servico').value,
            data:     document.getElementById('data').value,
            horario:  document.getElementById('horario').value
        };

        try {
            const res = await fetch('http://localhost:8080/api/agendamentos', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(agendamento)
            });

            if (res.ok) {
                msg.className = 'msg-retorno sucesso';
                msg.textContent = '✅ Agendamento realizado! Entraremos em contato para confirmar.';
                form.reset();
            } else {
                throw new Error('Erro no servidor');
            }
        } catch (err) {
            // Fallback: redireciona para WhatsApp se backend não estiver disponível
            const texto = `Olá! Quero agendar:\n👤 Nome: ${agendamento.nome}\n📱 Tel: ${agendamento.telefone}\n✂️ Serviço: ${agendamento.servico}\n📅 Data: ${agendamento.data} às ${agendamento.horario}`;
            const url = `https://wa.me/5534996416502?text=${encodeURIComponent(texto)}`;
            msg.className = 'msg-retorno sucesso';
            msg.textContent = '📲 Redirecionando para o WhatsApp...';
            setTimeout(() => window.open(url, '_blank'), 1200);
        }
    });
}
