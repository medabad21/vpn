<?php
/**
 * VPNShield theme functions.
 *
 * @package VPNShield
 */

if (!defined('ABSPATH')) {
    exit;
}

function vpnshield_theme_setup(): void
{
    add_theme_support('title-tag');
    add_theme_support('html5', array('search-form', 'comment-form', 'comment-list', 'gallery', 'caption', 'style', 'script'));
}
add_action('after_setup_theme', 'vpnshield_theme_setup');

function vpnshield_hide_admin_bar(): bool
{
    return false;
}
add_filter('show_admin_bar', 'vpnshield_hide_admin_bar');

function vpnshield_remove_default_assets(): void
{
    wp_dequeue_style('wp-block-library');
    wp_dequeue_style('wp-block-library-theme');
    wp_dequeue_style('global-styles');
    wp_dequeue_style('classic-theme-styles');
    wp_dequeue_script('wp-embed');
}
add_action('wp_enqueue_scripts', 'vpnshield_remove_default_assets', 100);

remove_action('wp_head', 'print_emoji_detection_script', 7);
remove_action('wp_print_styles', 'print_emoji_styles');
remove_action('wp_head', 'wp_generator');
remove_action('wp_enqueue_scripts', 'wp_enqueue_global_styles');
remove_action('wp_body_open', 'wp_global_styles_render_svg_filters');
