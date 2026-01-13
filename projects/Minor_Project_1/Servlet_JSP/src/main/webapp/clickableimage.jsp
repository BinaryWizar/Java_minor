<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Interactive image gallery with clickable images">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>Clickable Image Gallery</title>
    <link rel="stylesheet" href="clickable.css">
</head>

<body>
    <div class="container">
        <header>
            <h1>Beybladers</h1>
            <p class="subtitle">Click on any image to view details</p>
        </header>

        <main>
            <section class="gallery">
                <article class="image-card">
                    <a href="desc.jsp?img=1" target="_blank" rel="noopener noreferrer">
                        <div class="image-wrapper">
                            <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQPfidkPqmqwp1FePnyFidFV0KePxMkMNgNEA&s"
                                alt="Image1 - Click to view details">
                            <div class="image-overlay">
                                <div class="overlay-content">
                                    <h3 class="overlay-title">Tyson</h3>
                                    <p class="overlay-description">Click to view details</p>
                                </div>
                            </div>
                        </div>
                    </a>
                </article>

                <article class="image-card">
                    <a href="desc.jsp?img=2" target="_blank" rel="noopener noreferrer">
                        <div class="image-wrapper">
                            <img src="https://ih1.redbubble.net/image.2077371705.7461/flat,750x,075,f-pad,750x1000,f8f8f8.jpg"
                                alt="Image 2 - Click to view details">
                            <div class="image-overlay">
                                <div class="overlay-content">
                                    <h3 class="overlay-title">Kai</h3>
                                    <p class="overlay-description">Click to view details</p>
                                </div>
                            </div>
                        </div>
                    </a>
                </article>

                <article class="image-card">
                    <a href="desc.jsp?img=3" target="_blank" rel="noopener noreferrer">
                        <div class="image-wrapper">
                            <img src="https://pbs.twimg.com/media/GzIxVIoboAA-vOA.jpg"
                                alt="Image 3 - Click to view details">
                            <div class="image-overlay">
                                <div class="overlay-content">
                                    <h3 class="overlay-title">Daichi</h3>
                                    <p class="overlay-description">Click to view details</p>
                                </div>
                            </div>
                        </div>
                    </a>
                </article>

                <article class="image-card">
                    <a href="desc.jsp?img=4" target="_blank" rel="noopener noreferrer">
                        <div class="image-wrapper">
                            <img src="https://pbs.twimg.com/media/G4_vkHAbsAEKHI8.jpg"
                                alt="Image 4 - Click to view details">
                            <div class="image-overlay">
                                <div class="overlay-content">
                                    <h3 class="overlay-title">Ray</h3>
                                    <p class="overlay-description">Click to view details</p>
                                </div>
                            </div>
                        </div>
                    </a>
                </article>
            </section>
        </main>
    </div>
</body>

</html>