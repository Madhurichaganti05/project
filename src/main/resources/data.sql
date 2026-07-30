INSERT INTO categories (name, description, icon, member_count, exchange_count, featured) VALUES
('Programming', 'Exchange coding skills in various programming languages and frameworks', 'fas fa-code', 2340, 5120, true),
('Dancing', 'Learn various dance styles from salsa to hip-hop and share your moves', 'fas fa-music', 1870, 3450, false),
('Music', 'Exchange musical instrument skills, vocal training, and music theory', 'fas fa-guitar', 1950, 3780, false),
('Cooking', 'Share culinary techniques, recipes, and cultural cooking methods', 'fas fa-utensils', 2120, 4230, false),
('Fitness', 'Trade workout routines, yoga practices, and wellness techniques', 'fas fa-running', 2450, 4560, false),
('Art & Design', 'Exchange drawing, painting, graphic design, and other visual arts skills', 'fas fa-paint-brush', 1780, 3210, false);

INSERT INTO courses (title, description, image_url, duration, level) VALUES
('Full Stack Web Development', 'Master HTML, CSS, JavaScript, React, Node.js and build real-world applications.', 'https://c8.alamy.com/comp/KCM1K9/a-close-up-shot-of-the-company-logo-representing-the-youtube-app-icon-KCM1K9.jpg', '12 weeks', 'Advanced'),
('Data Science & Machine Learning', 'Learn Python, data analysis, visualization, and machine learning algorithms.', 'https://images.unsplash.com/photo-1552664730-d307ca884978?fm=jpg&q=60&w=3000&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8d29ya3Nob3B8ZW58MHx8MHx8fDA%3D', '16 weeks', 'Intermediate'),
('Digital Marketing Mastery', 'Learn SEO, social media marketing, Google Ads, and analytics to boost business growth.', 'https://www.dpsgs.org/sushant-lok/blog/public/assets/images/blog/banner/desktop/1669965915-ezgif.com-gif-maker-4-509x245-1.jpg', '10 weeks', 'Beginner');

INSERT INTO testimonials (author, text, image_url) VALUES
('Sarah Johnson, Web Developer', 'The web development course at SKILLHIVE completely transformed my career. I went from knowing nothing about coding to landing a job as a junior developer in just 6 months!', 'https://randomuser.me/api/portraits/women/45.jpg'),
('Michael Chen, Data Analyst', 'The instructors are amazing and the community support is incredible. I never felt alone in my learning journey and always had help when I needed it.', 'https://randomuser.me/api/portraits/men/32.jpg'),
('Jessica Williams, UX Designer', 'The UI/UX design course gave me the practical skills and confidence to start my own freelance business. The projects were challenging but so rewarding!', 'https://randomuser.me/api/portraits/women/68.jpg');