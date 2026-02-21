# Unit 5 - Personal Narrative / Interest Animation

## Introduction

Images are often used to portray our personal experiences and interests. We also use image filters and effects to change or enhance the mood of an image. When combined into collages and presentations, these images tell a story about who we are and what is important to us. Your goal is to create an animation using The Theater and Scene API that consists of images of your personal experiences and/or interests. In this animation, you will incorporate data related to these experiences and/or interests that can be organized in a 2D array, and use image filters and effects to change or enhance the mood of your images.
## Requirements

Use your knowledge of object-oriented programming, two-dimensional (2D) arrays, and algorithms to create your personal narrative collage or animation:
- **Write Scene subclasses** – Create two Scene subclasses: either two core parts of your personal life, or two components of a personal interest. Each class must contain a constructor and private instance variable with data related to the scene
- **Create at least two 2D arrays** – Create at least two 2D arrays to store the data that will make up your visualization.
Implement algorithms – Implement one or more algorithms that use loops and logic that operate on the data in your 2D arrays.
- **Create a visualization** – Create an animation that conveys the story of the data by illustrating the patterns or relationships in the data.
- **Image Filters** – Utilize the image filters created in this unit (and possible new filters) that show a personal flare to the images used in your animation.
- **Document your code** – Use comments to explain the purpose of the methods and code segments and note any preconditions and postconditions.

## UML Diagram


![UML Diagram for my project](image.png)

## Video



[![Thumbnail for my projet](thumbnail.png)](https://youtu.be/-hD_BPkIN3w)

## Story Description

My animation tells a short story about the game Dead by Daylight and the characters in it. The first scene introduces the game with the logo and shows the two main roles which are Killers and Survivors. This helps explain what the game is about. The second scene shows different characters and their perks. Each character has special abilities that make them unique. The data in my project is stored in 2D arrays. I used a 2D array called characterPerks to store the perk images for each character. I also used a 2D array called perkNames to store the names of each character’s three perks. These arrays help organize the characters and their abilities in rows and columns. The outer loop goes through each character, and the inner loop goes through each of their perks. This connects directly to the story because it shows how each character has their own set of special skills.
## Image Filter Analysis

One filter I used is applySepia(). This filter changes each pixel’s red, green, and blue values using a formula. It increases warm colors like red and brown, which gives the image an old or dramatic look. I used this on the logo to make the intro feel more serious.

Another filter I used is horrorRedFilter(). This filter increases the red value of each pixel and lowers the green and blue values. This makes the image look darker and more red. It matches the horror theme of the game.

I also created filters like colorShift() and adjustContrast(). The colorShift() filter adds a number to each color value, making the image brighter. The adjustContrast() filter multiplies each color value to make the colors stronger and more intense.