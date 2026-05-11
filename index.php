<?php
/**
 * Main VPNShield landing page.
 *
 * @package VPNShield
 */

get_header();

$vpns = array(
    array(
        'rank' => 1,
        'name' => 'NordVPN',
        'logo' => 'NV',
        'rating' => '4.9',
        'stars' => '★★★★★',
        'price' => '$3.39',
        'features' => array('Ultra-fast WireGuard speeds', 'Threat Protection malware blocking', '7,000+ servers worldwide'),
        'devices' => '10',
        'servers' => '7,000+',
        'guarantee' => '30 days',
    ),
    array(
        'rank' => 2,
        'name' => 'ExpressVPN',
        'logo' => 'EV',
        'rating' => '4.8',
        'stars' => '★★★★★',
        'price' => '$4.99',
        'features' => array('TrustedServer RAM-only network', 'Excellent streaming reliability', 'Simple apps for every device'),
        'devices' => '8',
        'servers' => '105 countries',
        'guarantee' => '30 days',
    ),
    array(
        'rank' => 3,
        'name' => 'Surfshark',
        'logo' => 'SS',
        'rating' => '4.7',
        'stars' => '★★★★★',
        'price' => '$2.19',
        'features' => array('Unlimited device connections', 'CleanWeb ad and tracker blocking', 'Budget-friendly long-term plans'),
        'devices' => 'Unlimited',
        'servers' => '3,200+',
        'guarantee' => '30 days',
    ),
    array(
        'rank' => 4,
        'name' => 'CyberGhost',
        'logo' => 'CG',
        'rating' => '4.6',
        'stars' => '★★★★☆',
        'price' => '$2.03',
        'features' => array('Streaming-optimized server lists', 'Beginner-friendly interface', 'Long 45-day money-back guarantee'),
        'devices' => '7',
        'servers' => '11,500+',
        'guarantee' => '45 days',
    ),
    array(
        'rank' => 5,
        'name' => 'PIA',
        'logo' => 'PIA',
        'rating' => '4.5',
        'stars' => '★★★★☆',
        'price' => '$2.03',
        'features' => array('Open-source VPN applications', 'Advanced privacy customization', 'Unlimited simultaneous devices'),
        'devices' => 'Unlimited',
        'servers' => '91 countries',
        'guarantee' => '30 days',
    ),
);
?>

<section class="vpnshield-hero">
    <div class="vpnshield-container vpnshield-hero-grid">
        <div>
            <span class="vpnshield-kicker">Updated for 2026</span>
            <h1>Best VPNs in 2026</h1>
            <p>Compare the fastest, safest, and best-value VPN services for streaming, privacy, travel, and everyday browsing.</p>
            <div class="vpnshield-hero-actions">
                <a class="vpnshield-button" href="#top-vpns">See Top Deals</a>
                <a class="vpnshield-button vpnshield-button--ghost" href="#comparison">Compare Features</a>
            </div>
            <div class="vpnshield-proof" aria-label="VPNShield trust highlights">
                <div class="vpnshield-proof-card">
                    <strong>5</strong>
                    <span>Top VPNs reviewed</span>
                </div>
                <div class="vpnshield-proof-card">
                    <strong>30+ hrs</strong>
                    <span>Research per update</span>
                </div>
                <div class="vpnshield-proof-card">
                    <strong>2026</strong>
                    <span>Fresh buying guide</span>
                </div>
            </div>
        </div>
        <aside class="vpnshield-hero-panel" aria-label="Best overall VPN score">
            <div class="vpnshield-score">
                <div>
                    <span class="vpnshield-kicker">Best Overall</span>
                    <h2>NordVPN</h2>
                    <p>High-speed protection, advanced security tools, and excellent global coverage.</p>
                </div>
                <div class="vpnshield-score-badge">9.8</div>
            </div>
            <ul class="vpnshield-panel-list">
                <li><span>Streaming</span><strong>Excellent</strong></li>
                <li><span>Privacy tools</span><strong>Advanced</strong></li>
                <li><span>Value</span><strong>Top pick</strong></li>
            </ul>
        </aside>
    </div>
</section>

<section id="top-vpns" class="vpnshield-section">
    <div class="vpnshield-container">
        <div class="vpnshield-section-heading">
            <h2>Top 5 VPN deals</h2>
            <p>Each provider below includes strong security basics, user-friendly apps, and a placeholder affiliate deal button.</p>
        </div>
        <div class="vpnshield-cards">
            <?php foreach ($vpns as $vpn) : ?>
                <article class="vpnshield-card">
                    <span class="vpnshield-rank">#<?php echo esc_html((string) $vpn['rank']); ?></span>
                    <div class="vpnshield-logo" aria-hidden="true"><?php echo esc_html($vpn['logo']); ?></div>
                    <h3><?php echo esc_html($vpn['name']); ?></h3>
                    <div class="vpnshield-stars" aria-label="<?php echo esc_attr($vpn['rating']); ?> out of 5 stars">
                        <?php echo esc_html($vpn['stars']); ?> <span><?php echo esc_html($vpn['rating']); ?></span>
                    </div>
                    <div class="vpnshield-price"><strong><?php echo esc_html($vpn['price']); ?></strong> / month</div>
                    <ul class="vpnshield-features">
                        <?php foreach ($vpn['features'] as $feature) : ?>
                            <li><?php echo esc_html($feature); ?></li>
                        <?php endforeach; ?>
                    </ul>
                    <a class="vpnshield-button" href="AFFILIATE_LINK_HERE" rel="nofollow sponsored">Get Deal</a>
                </article>
            <?php endforeach; ?>
        </div>
    </div>
</section>

<section id="comparison" class="vpnshield-section">
    <div class="vpnshield-container">
        <div class="vpnshield-section-heading">
            <h2>VPN comparison table</h2>
            <p>Quickly compare pricing, ratings, device limits, server networks, and refund windows.</p>
        </div>
        <div class="vpnshield-table-wrap">
            <table class="vpnshield-table">
                <thead>
                    <tr>
                        <th>Rank</th>
                        <th>VPN</th>
                        <th>Rating</th>
                        <th>From</th>
                        <th>Devices</th>
                        <th>Servers</th>
                        <th>Guarantee</th>
                        <th>Deal</th>
                    </tr>
                </thead>
                <tbody>
                    <?php foreach ($vpns as $vpn) : ?>
                        <tr>
                            <td><strong>#<?php echo esc_html((string) $vpn['rank']); ?></strong></td>
                            <td><strong><?php echo esc_html($vpn['name']); ?></strong></td>
                            <td><?php echo esc_html($vpn['stars']); ?> <?php echo esc_html($vpn['rating']); ?></td>
                            <td><?php echo esc_html($vpn['price']); ?>/mo</td>
                            <td><?php echo esc_html($vpn['devices']); ?></td>
                            <td><?php echo esc_html($vpn['servers']); ?></td>
                            <td><?php echo esc_html($vpn['guarantee']); ?></td>
                            <td><a class="vpnshield-mini-button" href="AFFILIATE_LINK_HERE" rel="nofollow sponsored">Get Deal</a></td>
                        </tr>
                    <?php endforeach; ?>
                </tbody>
            </table>
        </div>
    </div>
</section>

<section id="faq" class="vpnshield-section">
    <div class="vpnshield-container">
        <div class="vpnshield-section-heading">
            <h2>VPN FAQ</h2>
            <p>Answers to common questions before choosing a VPN service.</p>
        </div>
        <div class="vpnshield-faq">
            <article class="vpnshield-faq-item is-open">
                <button class="vpnshield-faq-question" type="button" aria-expanded="true" aria-controls="faq-answer-1">
                    What is the best VPN in 2026?
                    <span class="vpnshield-faq-icon" aria-hidden="true">+</span>
                </button>
                <div id="faq-answer-1" class="vpnshield-faq-answer">
                    NordVPN is our best overall pick for this sample affiliate page because it balances speed, security tools, global coverage, and ease of use.
                </div>
            </article>
            <article class="vpnshield-faq-item">
                <button class="vpnshield-faq-question" type="button" aria-expanded="false" aria-controls="faq-answer-2">
                    Are cheap VPNs safe?
                    <span class="vpnshield-faq-icon" aria-hidden="true">+</span>
                </button>
                <div id="faq-answer-2" class="vpnshield-faq-answer" hidden>
                    A low price can still be safe when the VPN uses strong encryption, a no-logs policy, modern protocols, and transparent security practices.
                </div>
            </article>
            <article class="vpnshield-faq-item">
                <button class="vpnshield-faq-question" type="button" aria-expanded="false" aria-controls="faq-answer-3">
                    Can a VPN help with streaming?
                    <span class="vpnshield-faq-icon" aria-hidden="true">+</span>
                </button>
                <div id="faq-answer-3" class="vpnshield-faq-answer" hidden>
                    Yes. Many premium VPNs offer fast servers and streaming-focused features, but access can vary by platform and region.
                </div>
            </article>
            <article class="vpnshield-faq-item">
                <button class="vpnshield-faq-question" type="button" aria-expanded="false" aria-controls="faq-answer-4">
                    Do I need a VPN on mobile?
                    <span class="vpnshield-faq-icon" aria-hidden="true">+</span>
                </button>
                <div id="faq-answer-4" class="vpnshield-faq-answer" hidden>
                    A mobile VPN can protect traffic on public Wi-Fi, reduce tracking, and make privacy protection more consistent across devices.
                </div>
            </article>
        </div>
    </div>
</section>

<?php
get_footer();
