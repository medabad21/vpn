<?php
/**
 * Theme header.
 *
 * @package VPNShield
 */
?><!doctype html>
<html <?php language_attributes(); ?>>
<head>
    <meta charset="<?php bloginfo('charset'); ?>">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style id="vpnshield-inline-style">
        <?php echo file_get_contents(get_stylesheet_directory() . '/style.css'); ?>
    </style>
    <?php wp_head(); ?>
</head>
<body <?php body_class('vpnshield-theme'); ?>>
<?php wp_body_open(); ?>
<header class="vpnshield-header">
    <div class="vpnshield-container">
        <nav class="vpnshield-nav" aria-label="Primary navigation">
            <a class="vpnshield-brand" href="<?php echo esc_url(home_url('/')); ?>" aria-label="VPNShield home">
                <span class="vpnshield-brand-mark" aria-hidden="true">🛡️</span>
                <span>VPNShield</span>
            </a>
            <div class="vpnshield-menu">
                <a href="#top-vpns">Top VPNs</a>
                <a href="#comparison">Compare</a>
                <a href="#faq">FAQ</a>
                <a class="vpnshield-button vpnshield-button--ghost" href="AFFILIATE_LINK_HERE">Get protected</a>
            </div>
        </nav>
    </div>
</header>
<main id="content" class="vpnshield-main">
