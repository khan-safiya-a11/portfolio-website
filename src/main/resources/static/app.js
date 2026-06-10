document.addEventListener('DOMContentLoaded', () => {
    
    /* ==========================================================================
       MOBILE NAVIGATION MENU
       ========================================================================== */
    const mobileToggle = document.querySelector('.mobile-toggle');
    const mobileNav = document.querySelector('.mobile-nav');
    const mobileLinks = document.querySelectorAll('.mobile-link');
    const header = document.querySelector('.header');

    // Toggle menu
    mobileToggle.addEventListener('click', () => {
        mobileToggle.classList.toggle('open');
        mobileNav.classList.toggle('open');
    });

    // Close menu when clicking a link
    mobileLinks.forEach(link => {
        link.addEventListener('click', () => {
            mobileToggle.classList.remove('open');
            mobileNav.classList.remove('open');
        });
    });

    // Shrink header on scroll
    window.addEventListener('scroll', () => {
        if (window.scrollY > 50) {
            header.classList.add('scrolled');
        } else {
            header.classList.remove('scrolled');
        }
    });

    /* ==========================================================================
       TYPEWRITER EFFECT
       ========================================================================== */
    const typewriterElement = document.getElementById('typewriter');
    const words = [
        "Artificial Intelligence.",
        "Full Stack Web Apps.",
        "Data Analytics & Insights.",
        "Machine Learning Models."
    ];
    let wordIndex = 0;
    let charIndex = 0;
    let isDeleting = false;
    let typingSpeed = 100;

    function type() {
        const currentWord = words[wordIndex];
        
        if (isDeleting) {
            // Remove character
            typewriterElement.textContent = currentWord.substring(0, charIndex - 1);
            charIndex--;
            typingSpeed = 50; // Faster deleting
        } else {
            // Add character
            typewriterElement.textContent = currentWord.substring(0, charIndex + 1);
            charIndex++;
            typingSpeed = 120; // Natural typing speed
        }

        // State changes
        if (!isDeleting && charIndex === currentWord.length) {
            // Pause at full word
            typingSpeed = 2000;
            isDeleting = true;
        } else if (isDeleting && charIndex === 0) {
            isDeleting = false;
            // Move to next word
            wordIndex = (wordIndex + 1) % words.length;
            typingSpeed = 500; // Small pause before next word
        }

        setTimeout(type, typingSpeed);
    }

    // Start typewriter
    if (typewriterElement) {
        setTimeout(type, 1000);
    }



    /* ==========================================================================
       SCROLL REVEAL ANIMATIONS (INTERSECTION OBSERVER)
       ========================================================================== */
    const revealElements = document.querySelectorAll('.reveal');
    
    const revealObserver = new IntersectionObserver((entries, observer) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('visible');
                observer.unobserve(entry.target);
            }
        });
    }, {
        threshold: 0.15,
        rootMargin: '0px 0px -50px 0px'
    });

    revealElements.forEach(el => revealObserver.observe(el));

    /* ==========================================================================
       ACTIVE LINK HIGHLIGHTING (SCROLL SPY) & NAVIGATION
       ========================================================================== */
    const sections = document.querySelectorAll('section');
    const navItems = document.querySelectorAll('.nav-links a, .mobile-link');

    window.addEventListener('scroll', () => {
        let currentSectionId = '';
        
        sections.forEach(section => {
            const sectionTop = section.offsetTop;
            const sectionHeight = section.clientHeight;
            if (window.scrollY >= (sectionTop - 150)) {
                currentSectionId = section.getAttribute('id');
            }
        });

        if (currentSectionId) {
            navItems.forEach(item => {
                item.classList.remove('active');
                if (item.getAttribute('href') === `#${currentSectionId}`) {
                    item.classList.add('active');
                }
            });
        }
    });

    /* ==========================================================================
       PROJECT CATEGORY FILTER
       ========================================================================== */
    const filterButtons = document.querySelectorAll('.filter-btn');
    const projectCards = document.querySelectorAll('.project-card');

    filterButtons.forEach(btn => {
        btn.addEventListener('click', () => {
            filterButtons.forEach(b => b.classList.remove('active'));
            btn.classList.add('active');

            const filterValue = btn.getAttribute('data-filter');

            projectCards.forEach(card => {
                const cardCategory = card.getAttribute('data-category');
                
                if (filterValue === 'all' || cardCategory === filterValue) {
                    card.style.display = 'flex';
                    card.style.animation = 'projectFadeIn 0.5s ease forwards';
                } else {
                    card.style.display = 'none';
                }
            });
        });
    });

    const styleSheet = document.createElement("style");
    styleSheet.textContent = `
        @keyframes projectFadeIn {
            from {
                opacity: 0;
                transform: scale(0.92);
            }
            to {
                opacity: 1;
                transform: scale(1);
            }
        }
    `;
    document.head.appendChild(styleSheet);

    /* ==========================================================================
       BACK TO TOP BUTTON
       ========================================================================== */
    const backToTopBtn = document.getElementById('back-to-top-btn');

    window.addEventListener('scroll', () => {
        if (window.scrollY > 500) {
            backToTopBtn.classList.add('show');
        } else {
            backToTopBtn.classList.remove('show');
        }
    });

    if (backToTopBtn) {
        backToTopBtn.addEventListener('click', () => {
            window.scrollTo({
                top: 0,
                behavior: 'smooth'
            });
        });
    }

    /* ==========================================================================
       CONTACT FORM - REAL SPRING BOOT API INTEGRATION
       Sends data to POST /api/contact on the Spring Boot backend.
       Messages are saved to your local MySQL database (portfolio_db).
       ========================================================================== */
    const contactForm = document.getElementById('contact-form');
    const formStatus = document.getElementById('form-status');

    if (contactForm) {
        contactForm.addEventListener('submit', async (e) => {
            e.preventDefault();

            // Reset status
            formStatus.className = 'form-status';
            formStatus.textContent = '';

            // Get form inputs
            const nameInput = document.getElementById('name');
            const emailInput = document.getElementById('email');
            const subjectInput = document.getElementById('subject');
            const messageInput = document.getElementById('message');

            // Get error spans
            const nameErr = document.getElementById('name-error');
            const emailErr = document.getElementById('email-error');
            const subjectErr = document.getElementById('subject-error');
            const messageErr = document.getElementById('message-error');

            // ---- Client-side Validation ----
            let isValid = true;

            if (!nameInput.value.trim()) {
                nameErr.classList.add('visible');
                isValid = false;
            } else {
                nameErr.classList.remove('visible');
            }

            const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!emailInput.value.trim() || !emailPattern.test(emailInput.value.trim())) {
                emailErr.classList.add('visible');
                isValid = false;
            } else {
                emailErr.classList.remove('visible');
            }

            if (!subjectInput.value.trim()) {
                subjectErr.classList.add('visible');
                isValid = false;
            } else {
                subjectErr.classList.remove('visible');
            }

            if (!messageInput.value.trim() || messageInput.value.trim().length < 10) {
                messageErr.classList.add('visible');
                isValid = false;
            } else {
                messageErr.classList.remove('visible');
            }

            if (!isValid) return;

            // ---- Show loading state ----
            const submitBtn = document.getElementById('submit-btn');
            const originalBtnHTML = submitBtn.innerHTML;

            submitBtn.disabled = true;
            submitBtn.innerHTML = `
                <span>Sending...</span>
                <i data-lucide="loader" style="animation: spin 1s linear infinite;"></i>
            `;
            if (window.lucide) window.lucide.createIcons();

            // ---- Build request payload (matches ContactMessageDto) ----
            const payload = {
                name: nameInput.value.trim(),
                email: emailInput.value.trim(),
                subject: subjectInput.value.trim(),
                message: messageInput.value.trim()
            };

            try {
                // ---- POST to Spring Boot REST API ----
                const response = await fetch('/api/contact', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        'Accept': 'application/json'
                    },
                    body: JSON.stringify(payload)
                });

                const data = await response.json();

                if (response.ok && data.success) {
                    // SUCCESS: Message saved to MySQL
                    formStatus.classList.add('success');
                    formStatus.textContent = `✓ ${data.message || 'Message sent successfully! I will reply to you soon.'}`;
                    contactForm.reset();
                } else {
                    // BACKEND VALIDATION ERROR
                    formStatus.classList.add('error');
                    if (data.errors) {
                        const errorList = Object.values(data.errors).join(', ');
                        formStatus.textContent = `✗ Validation error: ${errorList}`;
                    } else {
                        formStatus.textContent = `✗ ${data.message || 'Failed to send message. Please try again.'}`;
                    }
                }

            } catch (err) {
                // NETWORK ERROR (backend not running, etc.)
                console.error('Contact form error:', err);
                formStatus.classList.add('error');
                formStatus.textContent = '✗ Could not connect to server. Please ensure the backend is running and try again.';
            } finally {
                // ---- Restore button ----
                submitBtn.disabled = false;
                submitBtn.innerHTML = originalBtnHTML;
                if (window.lucide) window.lucide.createIcons();
            }
        });
    }

    const spinStyle = document.createElement("style");
    spinStyle.textContent = `
        @keyframes spin {
            from { transform: rotate(0deg); }
            to { transform: rotate(360deg); }
        }
        .form-status.error {
            color: #ff6b6b;
            background: rgba(255, 107, 107, 0.1);
            border: 1px solid rgba(255, 107, 107, 0.3);
            padding: 0.75rem 1rem;
            border-radius: 8px;
            margin-top: 1rem;
            display: block;
        }
        .form-status.success {
            color: #51cf66;
            background: rgba(81, 207, 102, 0.1);
            border: 1px solid rgba(81, 207, 102, 0.3);
            padding: 0.75rem 1rem;
            border-radius: 8px;
            margin-top: 1rem;
            display: block;
        }
    `;
    document.head.appendChild(spinStyle);
});
