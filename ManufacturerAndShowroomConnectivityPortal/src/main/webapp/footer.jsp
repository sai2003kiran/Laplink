<%@ page isELIgnored="false" %>
<style>
    footer { background-color: black; color: white; min-height: 50px; font-size: 0.9rem; display: flex; align-items: center; }
    .gold-gradient-text {
         background: linear-gradient(90deg, #FFD700, #FFC700, #FFB700);
         -webkit-background-clip: text;
         -webkit-text-fill-color: transparent;
         font-weight: 900;
         letter-spacing: 1.5px;
         text-transform: uppercase;
         display: inline-block;
        }

</style>
<footer class="fixed-bottom border-top py-2 bg-dark text-white">
    <div class="container-fluid d-flex flex-wrap justify-content-between align-items-center w-100">
        <div class="col-12 col-md-4"></div>
        <div class="col-12 col-md-4 text-center gold-gradient-text">
            <p class="mb-0">&copy; 2025 Company, All rights reserved</p>
        </div>
        <div class="col-12 col-md-4 text-center text-md-end gold-gradient-text"><span id="datetime"></span></div>
    </div>
</footer>
<script>
    function updateDateTime() {
      const now = new Date();
      const options = {
        year: 'numeric', month: 'short', day: 'numeric',
        hour: '2-digit', minute: '2-digit', second: '2-digit'
      };
      document.getElementById('datetime').textContent =
        now.toLocaleDateString('en-US', options);
    }
    setInterval(updateDateTime, 1000);
    updateDateTime();
</script>