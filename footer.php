<?php
/**
 * Theme footer.
 *
 * @package VPNShield
 */
?>
</main>
<footer class="vpnshield-footer">
    <div class="vpnshield-container vpnshield-footer-inner">
        <p>&copy; <?php echo esc_html(gmdate('Y')); ?> VPNShield. All rights reserved.</p>
        <p class="vpnshield-disclaimer">Affiliate disclosure: VPNShield may earn a commission when you buy through our placeholder links.</p>
    </div>
</footer>
<script>
(function () {
    var faqButtons = document.querySelectorAll('.vpnshield-faq-question');

    faqButtons.forEach(function (button) {
        button.addEventListener('click', function () {
            var item = button.closest('.vpnshield-faq-item');
            var answer = document.getElementById(button.getAttribute('aria-controls'));
            var isOpen = item.classList.toggle('is-open');

            button.setAttribute('aria-expanded', isOpen ? 'true' : 'false');
            if (answer) {
                answer.hidden = !isOpen;
            }
        });
    });
}());
</script>
<?php wp_footer(); ?>
</body>
</html>
